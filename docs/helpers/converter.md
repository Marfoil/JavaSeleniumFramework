---
title: Converter
parent: Helpers
nav_order: 11
---

# Converter

Date/time parsing, JSON serialization, and string formatting utilities.

**Location:** `src/main/java/helpers/Converter.java`

## DateTime Parsing

```java
// Parse various datetime formats to OffsetDateTime (UTC)
OffsetDateTime dt = Converter.parseDateTimeString("2024-03-15T10:30:00Z");
OffsetDateTime dt2 = Converter.parseDateTimeString("2024-03-15 10:30:00");

// Parse time string to OffsetTime
OffsetTime time = Converter.parseTimeString("10:30:00+02:00");
```

### Supported DateTime Formats
- `ISO_DATE_TIME`
- `ISO_OFFSET_DATE_TIME`
- `ISO_INSTANT`
- `yyyy-MM-dd HH:mm:ss.SX`
- `yyyy-MM-dd HH:mm:ssX`
- `yyyy-MM-dd HH:mm:ss`

## JSON Operations

```java
// Deserialize Configuration.json
ConfigurationList config = Converter.fromJsonString(jsonString);

// Serialize to JSON
String json = Converter.toJsonString(configObject);

// Convert between JSONObject and String
String str = Converter.fromJsonToString(jsonObject);
JSONObject obj = Converter.fromStringToJson(jsonString);

// Read JSON file to string
String fileContent = Converter.fromJsonPathToString("/path/to/file.json");
```

## String Utilities

```java
// Capitalize first letter only
Converter.capitalizeOnlyFirstLetter("hello world"); // "Hello world"

// Title case
Converter.capitalizeAllFirstLetters("hello world"); // "Hello World"
```

## Method Reference

| Method | Returns | Description |
|--------|---------|-------------|
| `parseDateTimeString(String)` | `OffsetDateTime` | Parse datetime to UTC |
| `parseTimeString(String)` | `OffsetTime` | Parse time string |
| `fromJsonString(String)` | `ConfigurationList` | Deserialize config JSON |
| `toJsonString(ConfigurationList)` | `String` | Serialize config to JSON |
| `fromJsonToString(JSONObject)` | `String` | JSONObject to string |
| `fromStringToJson(String)` | `JSONObject` | String to JSONObject |
| `fromJsonPathToString(String)` | `String` | Read JSON file |
| `capitalizeOnlyFirstLetter(String)` | `String` | Capitalize first char |
| `capitalizeAllFirstLetters(String)` | `String` | Title case |
