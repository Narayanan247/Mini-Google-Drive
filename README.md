# Mini Google Drive - Distributed File Storage System

## Overview

This project implements a **Distributed File Storage System** akin to a simplified version of Google Drive or Dropbox. It allows users to upload, download, search, and delete files across multiple simulated storage nodes using consistent hashing and replication strategies.

---

## Features Implemented

- **File Upload**
  - Upload files via REST API.
  - Files are stored reliably across multiple simulated storage nodes.
  - Unique file IDs generated for each stored file.

- **File Download**
  - Download files as byte streams.
  - Proper HTTP headers to support attachment downloads.

- **File Search**
  - Search files by filename using partial matching.
  - Retrieving file metadata from the database.

- **File Delete**
  - Delete files and their associated metadata.
  - Handles missing files gracefully.

- **Distributed Storage Basics**
  - Consistent hashing used for distributing files among storage nodes.
  - Files replicated across multiple nodes for fault tolerance.

- **Caching Layer**
  - Simple in-memory LRU cache for file metadata to improve performance.

- **Monitoring and Scheduling**
  - Background job scheduler running replication checks using Spring `@Scheduled`.

- **RESTful APIs**
  - `POST /files/upload` — Upload a file.
  - `GET /files/download/{fileId}` — Download a file.
  - `DELETE /files/delete/{fileId}` — Delete a file.
  - `GET /files/search?filename=xyz` — Search files by name.

---

## Technologies Used

- Java 24, Spring Boot 3.5.4
- Spring Data JPA with Hibernate
- MySQL (or any SQL database) for metadata storage
- RESTful API design principles
- Consistent Hashing for distributed file placement
- LRU Cache implemented with Java LinkedHashMap
- Scheduling with Spring’s `@Scheduled` for background jobs

---

## Project Structure

- **Model**
  - `FileMetadata` – Entity representing file metadata stored in the database.

- **Storage**
  - `StorageNode` – Simulates individual storage servers using local directories.
  - `ConsistentHashing` – Implements consistent hashing algorithm for node mapping.

- **Cache**
  - `LRUCache` – In-memory least recently used cache for file metadata.

- **Service**
  - `FileService` – Business logic for upload, download, search, delete, replication, and caching.

- **Controller**
  - `FileController` – REST API endpoints.

- **Scheduler**
  - `JobScheduler` – Background replication check jobs.

---

## Setup Instructions

1. **Database Setup**
   - Configure and run a MySQL or PostgreSQL database.
   - Update the datasource configuration in `application.properties`.

2. **Build project**
   - Compile and build using Maven or your preferred IDE.

3. **Run application**
   - Run the main class `MinigoogledriveApplication`.
   - Default server port `8080` will be used.

4. **Testing APIs**
   - Use Postman or similar tool to test upload, download, search, and delete APIs.
   - Storage nodes simulated as local folders inside `C:/minigoogledrive_storage/Node1`, `Node2`, etc.

---

## Future Enhancements

- User authentication and authorization.
- Directory/folder hierarchy with traversal support.
- File versioning and conflict resolution.
- Chunked file upload/download with resumability.
- Advanced fault tolerance and automatic failover.
- Comprehensive logging, monitoring and alerting.
- Encryption of files at rest and in transit.
- Frontend UI for user-friendly access.

---

## Project Benefits

- Demonstrates practical use of multiple key concepts:
  - Operating Systems: file handling, scheduling.
  - Distributed Systems: consistent hashing, replication.
  - Database Management: metadata storage and queries.
  - Object-Oriented Programming: clean abstraction and modular design.
  - System Design and RESTful API architecture.


---
