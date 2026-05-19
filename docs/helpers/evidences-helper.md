---
title: EvidencesHelper
parent: Helpers
nav_order: 8
---

# EvidencesHelper

Captures test execution evidence -- screenshots, execution timing logs, and Allure environment metadata.

**Location:** `src/main/java/helpers/EvidencesHelper.java`

## Execution Log File

Creates a chapter-format log file that tracks step timing (useful for video chapter markers):

```java
EvidencesHelper evidences = new EvidencesHelper();
evidences.createTestExecutionDetailsLogFile("Login_Test");
evidences.addStepToTestExecutionDetailsLogFile(2, "Fill username", 5000000000L); // 5 seconds in nanos
```

Output (`target/evidences/Login_Test.txt`):
```
CHAPTER01=00:00:00.000
CHAPTER01NAME=Step 1 - SETUP
CHAPTER02=00:00:05.000
CHAPTER02NAME=Step 2 - Fill username
```

## Image Conversion

Convert PNG screenshots to JPG for smaller Allure attachments:

```java
byte[] pngScreenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
byte[] jpgScreenshot = EvidencesHelper.pngBytesToJpgBytes(pngScreenshot);
```

## Allure Environment File

Writes `target/allure-results/environment.properties` with test run metadata:

```java
EvidencesHelper.writeAllureEnvironmentFile();
```

Generates:
```properties
Hostname=MY-MACHINE
Browsers=[Chrome, Firefox, Edge]
Base.URL=https://www.saucedemo.com/
```

This appears in the Allure report's "Environment" widget.

## Method Reference

| Method | Description |
|--------|-------------|
| `pngBytesToJpgBytes(byte[])` | Convert PNG to JPG bytes |
| `createTestExecutionDetailsLogFile(String)` | Create chapter log file |
| `addStepToTestExecutionDetailsLogFile(int, String, long)` | Append step timing |
| `writeAllureEnvironmentFile()` | Write Allure environment.properties |
