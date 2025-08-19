package com.narayanan247.minigoogledrive.service;

import com.narayanan247.minigoogledrive.cache.LRUCache;
import com.narayanan247.minigoogledrive.model.FileMetadata;
import com.narayanan247.minigoogledrive.repository.FileMetadataRepository;
import com.narayanan247.minigoogledrive.storage.ConsistentHashing;
import com.narayanan247.minigoogledrive.storage.StorageNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class FileService {

    @Autowired
    private FileMetadataRepository fileMetadataRepository;

    private final ConsistentHashing consistentHashing = new ConsistentHashing(100);
    private final LRUCache<String, FileMetadata> metadataCache = new LRUCache<>(100);

    private final int replicationFactor = 2;
    private final String baseStorageDir = "C:/minigoogledrive_storage";

    @PostConstruct
    public void initializeNodes() {
        // Simulate three storage nodes
        consistentHashing.addNode(new StorageNode("Node1", baseStorageDir));
        consistentHashing.addNode(new StorageNode("Node2", baseStorageDir));
        consistentHashing.addNode(new StorageNode("Node3", baseStorageDir));
    }

    public void storeFile(MultipartFile multipartFile) throws IOException {
        String fileId = UUID.randomUUID().toString();
        byte[] fileContent = multipartFile.getBytes();

        List<StorageNode> replicaNodes = getReplicaNodes(fileId);
        for (StorageNode node : replicaNodes) {
            node.storeFile(fileId, fileContent);
        }

        List<String> nodeIds = replicaNodes.stream().map(StorageNode::getNodeId).collect(Collectors.toList());
        FileMetadata metadata = new FileMetadata();
        metadata.setFileId(fileId);
        metadata.setFileName(multipartFile.getOriginalFilename());
        metadata.setSize(multipartFile.getSize());
        metadata.setStorageNodes(nodeIds);

        fileMetadataRepository.save(metadata);
        metadataCache.put(fileId, metadata);
    }

    public List<FileMetadata> searchFiles(String filename) {
        return fileMetadataRepository.findByFileNameContaining(filename);
    }

    public byte[] getFileById(String fileId) throws IOException {
        FileMetadata metadata = getMetadataById(fileId);
        if (metadata == null) {
            throw new IOException("Metadata not found for fileId " + fileId);
        }

        for (String nodeId : metadata.getStorageNodes()) {
            StorageNode node = consistentHashing.getNodes().stream()
                    .filter(n -> n.getNodeId().equals(nodeId))
                    .findFirst()
                    .orElse(null);
            if (node != null && node.hasFile(fileId)) {
                return node.readFile(fileId);
            }
        }

        throw new IOException("File content not found in any storage node for fileId " + fileId);
    }

    public FileMetadata getMetadataById(String fileId) {
        if (metadataCache.containsKey(fileId)) {
            return metadataCache.get(fileId);
        }
        Optional<FileMetadata> metaOpt = fileMetadataRepository.findById(fileId);
        metaOpt.ifPresent(metadata -> metadataCache.put(metadata.getFileId(), metadata));
        return metaOpt.orElse(null);
    }

    public void deleteFile(String fileId) throws IOException {
        FileMetadata metadata = getMetadataById(fileId);
        if (metadata == null) {
            throw new IOException("Metadata not found for deletion: " + fileId);
        }

        boolean anyDeleted = false;
        for (String nodeId : metadata.getStorageNodes()) {
            StorageNode node = consistentHashing.getNodes().stream()
                    .filter(n -> n.getNodeId().equals(nodeId))
                    .findFirst()
                    .orElse(null);
            if (node != null && node.hasFile(fileId)) {
                node.deleteFile(fileId);
                anyDeleted = true;
            }
        }

        if (!anyDeleted) {
            throw new IOException("File not found in any storage node for deletion: " + fileId);
        }

        fileMetadataRepository.deleteById(fileId);
        metadataCache.remove(fileId);
    }

    private List<StorageNode> getReplicaNodes(String fileId) {
        StorageNode primaryNode = consistentHashing.getNode(fileId);
        List<StorageNode> nodeList = consistentHashing.getNodes();
        if (primaryNode == null) {
            throw new IllegalStateException("No storage nodes available");
        }
        int primaryIndex = nodeList.indexOf(primaryNode);
        List<StorageNode> replicas = new ArrayList<>();
        for (int i = 0; i < replicationFactor; i++) {
            StorageNode node = nodeList.get((primaryIndex + i) % nodeList.size());
            replicas.add(node);
        }
        return replicas;
    }
}
