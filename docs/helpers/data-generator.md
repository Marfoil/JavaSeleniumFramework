---
title: DataGenerator
parent: Helpers
nav_order: 2
---

# DataGenerator

Generate random test data and manipulate dates with timezone support.

**Location:** `src/main/java/helpers/DataGenerator.java`

## Random Data

```java
// Random alphanumeric string
String name = DataGenerator.generateRandomString(10); // "aB3xK9mPq2"

// Random integer in range
int num = DataGenerator.generateRandomInteger(1, 100); // 42

// Character outside standard allowed set (for negative testing)
String invalid = DataGenerator.generateNotAllowedString(); // e.g., "ƒsample"
```

## Date Generation

```java
// Current date in any format
String today = DataGenerator.getDate("yyyy-MM-dd");       // "2024-03-15"
String now = DataGenerator.getDate("yyyy-MM-dd HH:mm:ss"); // "2024-03-15 14:30:00"

// Current date in GMT
String gmtDate = DataGenerator.getDateGTM("yyyy-MM-dd");

// Random date in past 2 years
Instant randomDate = DataGenerator.generateRandomDate();

// Date N seconds ago
Instant past = DataGenerator.generateDateModifiedByAmountOfSeconds(3600); // 1 hour ago
```

## Date Arithmetic

Supports: `seconds`, `minutes`, `hours`, `days`, `weeks`, `months`, `years` (singular or plural).

```java
// Add to current date
String future = DataGenerator.addToCurrentDate("yyyy-MM-dd", "30 days", ZoneOffset.UTC);

// Subtract from current date
String past = DataGenerator.substractFromCurrentDate("yyyy-MM-dd", "2 months", ZoneOffset.UTC);

// Add to specific date
String result = DataGenerator.addToGivenDate(
    "yyyy-MM-dd HH:mm:ss",
    "1 year",
    ZoneOffset.UTC,
    "2024-01-15 10:00:00"
);
```

## Method Reference

| Method | Returns | Description |
|--------|---------|-------------|
| `generateRandomString(int)` | `String` | Random alphanumeric |
| `generateRandomInteger(int, int)` | `Integer` | Random int in [min, max) |
| `generateNotAllowedString()` | `String` | Invalid character string |
| `getDate(String)` | `String` | Current date formatted |
| `getDateGTM(String)` | `String` | Current date in GMT |
| `generateRandomDate()` | `Instant` | Random past date |
| `generateDateModifiedByAmountOfSeconds(int)` | `Instant` | Date N seconds ago |
| `addToCurrentDate(String, String, ZoneOffset)` | `String` | Add time to now |
| `substractFromCurrentDate(String, String, ZoneOffset)` | `String` | Subtract time from now |
| `addToGivenDate(String, String, ZoneOffset, String)` | `String` | Add time to given date |
