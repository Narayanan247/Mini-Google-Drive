package com.narayanan247.minigoogledrive.storage;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;

public class ConsistentHashing {

    private final SortedMap<Integer, StorageNode> ring = new TreeMap<>();
    private final List<StorageNode> nodes = new ArrayList<>();
    private final int numberOfReplicas;

    public ConsistentHashing(int numberOfReplicas) {
        this.numberOfReplicas = numberOfReplicas;
    }

    private int hash(String key) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] digest = md.digest(key.getBytes(StandardCharsets.UTF_8));
            return ((digest[3] & 0xFF) << 24) |
                    ((digest[2] & 0xFF) << 16) |
                    ((digest[1] & 0xFF) << 8)  |
                    (digest[0] & 0xFF);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }


    public void addNode(StorageNode node) {
        nodes.add(node);
        for (int i = 0; i < numberOfReplicas; i++) {
            int hash = hash(node.getNodeId() + i);
            ring.put(hash, node);
        }
    }

    public void removeNode(StorageNode node) {
        nodes.remove(node);
        for (int i = 0; i < numberOfReplicas; i++) {
            int hash = hash(node.getNodeId() + i);
            ring.remove(hash);
        }
    }

    public StorageNode getNode(String key) {
        if (ring.isEmpty()) {
            return null;
        }
        int hash = hash(key);
        if (!ring.containsKey(hash)) {
            SortedMap<Integer, StorageNode> tailMap = ring.tailMap(hash);
            hash = tailMap.isEmpty() ? ring.firstKey() : tailMap.firstKey();
        }
        return ring.get(hash);
    }

    public List<StorageNode> getNodes() {
        return Collections.unmodifiableList(nodes);
    }
}
