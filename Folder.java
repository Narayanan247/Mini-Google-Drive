// Folder.java
package com.narayanan247.minigoogledrive.model;

import java.util.HashMap;
import java.util.Map;

public class Folder {
    private String folderId;
    private String folderName;
    private Map<String, FileMetadata> files; // filename -> FileMetadata
    private Map<String, Folder> subFolders;  // folderName -> Folder

    public Folder(String folderId, String folderName) {
        this.folderId = folderId;
        this.folderName = folderName;
        this.files = new HashMap<>();
        this.subFolders = new HashMap<>();
    }

    // Add file
    public void addFile(FileMetadata file) {
        files.put(file.getFileName(), file);
    }

    // Add subfolder
    public void addFolder(Folder folder) {
        subFolders.put(folder.getFolderName(), folder);
    }

    // Delete file
    public void deleteFile(String fileName) {
        files.remove(fileName);
    }

    // Delete folder
    public void deleteFolder(String folderName) {
        subFolders.remove(folderName);
    }

    // Getters
    public String getFolderId() {
        return folderId;
    }

    public String getFolderName() {
        return folderName;
    }
}
