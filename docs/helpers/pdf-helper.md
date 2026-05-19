---
title: PDFHelper
parent: Helpers
nav_order: 4
---

# PDFHelper

PDF content validation using [Apache PDFBox](https://pdfbox.apache.org/).

**Location:** `src/main/java/helpers/PDFHelper.java`

## Content Validation

```java
// Assert PDF contains text
PDFHelper.checkPdfContains("/path/to/file.pdf", "Expected text");

// Assert PDF does NOT contain text
PDFHelper.checkPdfDoesNotContain("/path/to/file.pdf", "Unwanted text");

// Assert PDF contains regex pattern
PDFHelper.checkPdfContainsRegex("/path/to/file.pdf", "Order #\\d+");

// Assert text appears exactly N times
PDFHelper.checkPdfContainsValueNumberOfTimes("/path/to/file.pdf", "Approved", 3);
```

Content is normalized (newlines removed) before comparison.

## Page Count

```java
PDFHelper.checkPdfNumberOfPages("/path/to/file.pdf", 5);
```

## Method Reference

| Method | Description |
|--------|-------------|
| `checkPdfContains(String, String)` | Assert text exists |
| `checkPdfDoesNotContain(String, String)` | Assert text absent |
| `checkPdfContainsRegex(String, String)` | Assert regex pattern match |
| `checkPdfContainsValueNumberOfTimes(String, String, int)` | Assert occurrence count |
| `checkPdfNumberOfPages(String, int)` | Assert page count |
