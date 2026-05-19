---
title: SortValidation
parent: Helpers
nav_order: 9
---

# SortValidation

Validate that lists are correctly sorted.

**Location:** `src/main/java/helpers/SortValidation.java`

## Usage

```java
List<String> productNames = getProductNames();

// Assert ascending (A-Z)
SortValidation.checkListIsAscSorted(productNames);

// Assert descending (Z-A)
SortValidation.checkListIsDescSorted(productNames);

// Assert custom order (comma-separated string)
SortValidation.checkListIsCustomSorted(productNames, "Apple,Banana,Cherry");

// Assert custom order (list)
SortValidation.checkListIsCustomSorted(productNames, expectedOrder);

// Soft assert: same size + each element contains expected (partial match)
SortValidation.checkListIsCustomSortedAndContainsElements(actualList, expectedList);
```

## Method Reference

| Method | Description |
|--------|-------------|
| `checkListIsAscSorted(List<String>)` | Assert alphabetically ascending |
| `checkListIsDescSorted(List<String>)` | Assert alphabetically descending |
| `checkListIsCustomSorted(List<String>, String)` | Assert matches comma-separated order |
| `checkListIsCustomSorted(List<String>, List<String>)` | Assert matches expected list |
| `checkListIsCustomSortedAndContainsElements(List<String>, List<String>)` | Soft assert size + partial contains |
