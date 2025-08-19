package com.narayanan247.minigoogledrive.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "file_metadata")
public class FileMetadata {

    @Id
    private String fileId;

    private String fileName;

    private long size;

    private String ownerId;

    private String version;

    @ElementCollection(fetch = FetchType.EAGER)
    private List<String> storageNodes;

    public FileMetadata() {}

    public FileMetadata(String fileId, String fileName, long size, String ownerId, String version, List<String> storageNodes) {
        this.fileId = fileId;
        this.fileName = fileName;
        this.size = size;
        this.ownerId = ownerId;
        this.version = version;
        this.storageNodes = storageNodes;
    }

    // Getters and Setters below

    public String getFileId() { return fileId; }
    public void setFileId(String fileId) { this.fileId = fileId; }
    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }
    public long getSize() { return size; }
    public void setSize(long size) { this.size = size; }
    public String getOwnerId() { return ownerId; }
    public void setOwnerId(String ownerId) { this.ownerId = ownerId; }
    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }
    public List<String> getStorageNodes() { return storageNodes; }
    public void setStorageNodes(List<String> storageNodes) { this.storageNodes = storageNodes; }
}
