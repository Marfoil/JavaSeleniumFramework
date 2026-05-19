---
title: CSVHelper
parent: Helpers
nav_order: 5
---

# CSVHelper

CSV file comparison with detailed difference reporting.

**Location:** `src/main/java/helpers/CSVHelper.java`

## Usage

```java
boolean identical = CSVHelper.compareCSVFiles(
    "/path/to/expected.csv",
    "/path/to/actual.csv"
);

assertThat(identical).isTrue();
```

## How It Works

1. Reads both CSV files (comma-delimited)
2. Compares row count -- reports if different
3. Compares column count per row -- reports if different
4. Compares each cell value -- reports position and values

### Console Output on Differences

```
Difference at row 3, column 2: 'expected_value' vs 'actual_value'
Difference at row 5, column 1: 'John' vs 'Jane'
```

## Method Reference

| Method | Description |
|--------|-------------|
| `compareCSVFiles(String, String)` | Compare two CSV files cell-by-cell |
