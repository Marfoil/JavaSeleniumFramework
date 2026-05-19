---
title: ImageComparisonHelper
parent: Helpers
nav_order: 3
---

# ImageComparisonHelper

Visual regression testing via baseline screenshot comparison using [AShot](https://github.com/pazone/ashot).

**Location:** `src/main/java/helpers/ImageComparisonHelper.java`

## How It Works

1. First run: no baseline exists, so the framework **creates the baseline** and fails the test
2. Subsequent runs: captures a new screenshot and compares it pixel-by-pixel against the baseline
3. Differences are saved to the `result/` directory

## Directories

| Directory | Purpose |
|-----------|---------|
| `src/screenshots/baseline/` | Expected (golden) screenshots |
| `src/screenshots/actual/` | Current run screenshots |
| `src/screenshots/result/` | Difference images |

## Element Screenshot Comparison

```java
boolean isMatch = ImageComparisonHelper.checkElementScreenshotIsCorrect(
    driver,
    myElement,
    "login-page",          // folder name
    "username-field.png"   // image name
);
assertThat(isMatch).isTrue();
```

## Full Page Screenshot Comparison

```java
ImageComparisonHelper.checkScreenshot(
    driver,
    "dashboard",           // folder name
    "full-page.png"        // image name
);
```

## Base64 Image Comparison

Compare images stored as base64 `src` attributes (e.g., canvas elements, inline images):

```java
boolean isMatch = ImageComparisonHelper.checkSrcImageElementIsCorrect(
    driver,
    canvasElement,
    "charts",
    "scatter-plot.srcimage"
);
```

## Setup

Initialize directories before first use:

```java
ImageComparisonHelper.ashotConfig(); // Creates baseline/, actual/, result/
```

Clean results between runs:

```java
ImageComparisonHelper.deleteResults(); // Empties actual/ and result/
```

## Method Reference

| Method | Description |
|--------|-------------|
| `checkElementScreenshotIsCorrect(WebDriver, WebElement, String, String)` | Compare element to baseline |
| `checkScreenshot(WebDriver, String, String)` | Compare full page to baseline |
| `checkSrcImageElementIsCorrect(WebDriver, WebElement, String, String)` | Compare image src attribute |
| `compareImageFiles(File, File)` | Compare two PNG files |
| `compareImageSrcFiles(String, String)` | Compare two base64 images |
| `decodeBase64ToImage(String)` | Decode base64 to BufferedImage |
| `ashotConfig()` | Create directories |
| `deleteResults()` | Clean actual and result dirs |
