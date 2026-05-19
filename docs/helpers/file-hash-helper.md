---
title: FileHashHelper
parent: Helpers
nav_order: 10
---

# FileHashHelper

Calculate file checksums for integrity verification.

**Location:** `src/main/java/helpers/FileHashHelper.java`

## Usage

```java
String hash = FileHashHelper.getFileChecksum("/path/to/file.zip");
// Returns SHA-512 hex string, e.g.: "cf83e1357eefb8bd..."

assertThat(hash).isEqualTo(expectedHash);
```

## Algorithm

SHA-512 via Apache Commons Codec `DigestUtils`.

## Method Reference

| Method | Description |
|--------|-------------|
| `getFileChecksum(String)` | SHA-512 hex-encoded checksum of file |
