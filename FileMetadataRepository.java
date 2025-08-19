package com.narayanan247.minigoogledrive.repository;

import com.narayanan247.minigoogledrive.model.FileMetadata;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FileMetadataRepository extends JpaRepository<FileMetadata, String> {
    List<FileMetadata> findByFileNameContaining(String filename);
}
