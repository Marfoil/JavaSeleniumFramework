---
title: TestDataHelper
parent: Helpers
nav_order: 7
---

# TestDataHelper

File system utilities for creating, reading, searching, and managing test data files and archives.

**Location:** `src/main/java/helpers/TestDataHelper.java`

## Directory Operations

```java
TestDataHelper.createDirectory("/path/to/dir");
TestDataHelper.cleanDirectory("/path/to/dir");         // Remove contents
TestDataHelper.cleanOrCreateDirectory("/path/to/dir"); // Create or clean (with retry)
```

## File Operations

```java
// Create empty file
TestDataHelper.createFile("/path/to/file.txt");

// Delete file
TestDataHelper.deleteFile("/path/to/file.txt");

// Read file as string
String content = TestDataHelper.readFileAsString("/path/to/file.txt");

// Replace text in file
TestDataHelper.replaceInFile("/path/to/file.txt", "old", "new");

// Replace and write to different file
TestDataHelper.replaceInFile("/input.txt", "/output.txt", "old", "new");
```

## File Assertions

```java
// Assert file exists and has content
TestDataHelper.checkFileExists("/path/to/file.pdf");

// Assert file exists with approximate size (within 10%)
TestDataHelper.checkFileExistsInFolderWithFileSize("/folder", "file.pdf", 1024000);

// Recursive search (regex pattern)
boolean found = TestDataHelper.checkFileExistsInFolderAndSubfolders("/folder", "report_\\d+\\.pdf");

// Find file path recursively
String path = TestDataHelper.findFileInFolderAndSubfolders("/folder", "report_\\d+\\.pdf");

// Get most recently modified file (wildcard filter)
String latest = TestDataHelper.getLastModifiedFilePathAtFolder("/folder", "*.csv");
```

## ZIP Operations

```java
// Create zip from file
TestDataHelper.createZipFile("/output.zip", "/file-to-zip.txt");

// Extract zip (to parent directory)
TestDataHelper.unzipFile("/path/to/archive.zip");

// Extract to specific directory
TestDataHelper.unzipFile("/archive.zip", "/extract/here");

// Extract password-protected zip
TestDataHelper.unzipFileWithPassword("/secure.zip", "myPassword");
TestDataHelper.unzipFileWithPassword("/secure.zip", "/extract/here", "myPassword");

// Extract from InputStream
TestDataHelper.unzipInputStream(inputStream, "/extract/here", "output.zip");

// Delete zip
TestDataHelper.deleteZipFile("/output.zip");
```

## Base64 and Stream Conversion

```java
// Decode base64 to file
TestDataHelper.base64ToFile(base64String, "/output/dir", "decoded-file.pdf");

// Write InputStream to file
TestDataHelper.inputStreamToFile(inputStream, "/output/dir", "response.bin");
```

## JSON Schema

```java
// Read schema file
String schema = TestDataHelper.readJsonSchemaFile("users-list.json");

// Get schema path
String path = TestDataHelper.getJsonSchemaFolderPath("users-list.json");
```

Schemas are in: `src/main/java/data/testdata/jsonschemas/`

## Log Validation

```java
// Verify all log entries fall within date range
boolean valid = TestDataHelper.validateLogDateRange(
    "/path/to/app.log",
    "2024-01-01",
    "2024-01-31"
);
```

Expects log lines starting with `yyyy-MM-dd` format.
