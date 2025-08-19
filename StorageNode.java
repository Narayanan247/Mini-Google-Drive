package com.narayanan247.minigoogledrive.storage;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class StorageNode {

    private final String nodeId;
    private final String storagePath;

    public StorageNode(String nodeId, String baseDir) {
        this.nodeId = nodeId;
        this.storagePath = baseDir + File.separator + nodeId;
        File dir = new File(storagePath);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    public String getNodeId() {
        return nodeId;
    }

    public Path storeFile(String fileId, byte[] content) throws IOException {
        Path filePath = Paths.get(storagePath, fileId);
        Files.write(filePath, content);
        return filePath;
    }

    public byte[] readFile(String fileId) throws IOException {
        Path filePath = Paths.get(storagePath, fileId);
        if (!Files.exists(filePath)) {
            throw new IOException("File not found on node " + nodeId);
        }
        return Files.readAllBytes(filePath);
    }

    public void deleteFile(String fileId) throws IOException {
        Path filePath = Paths.get(storagePath, fileId);
        if (Files.exists(filePath)) {
            Files.delete(filePath);
        } else {
            throw new IOException("File not found for deletion on node " + nodeId);
        }
    }

    public boolean hasFile(String fileId) {
        Path filePath = Paths.get(storagePath, fileId);
        return Files.exists(filePath);
    }
}
