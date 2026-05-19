---
title: JsonSchemaValidator
parent: Helpers
nav_order: 6
---

# JsonSchemaValidatorHelper

Validate API responses against JSON Schema definitions using [NetworkNT JSON Schema Validator](https://github.com/networknt/json-schema-validator).

**Location:** `src/main/java/helpers/JsonSchemaValidatorHelper.java`

## Usage

```java
JsonSchemaValidatorHelper.checkResponseJsonSchema(
    responseBody,     // JSON string to validate
    "users-list",     // Schema file name (without .json)
    "V7"              // JSON Schema version
);
```

The assertion fails if the response doesn't match the schema. All validation errors are printed to console.

## Schema File Location

Schemas are stored in: `src/main/java/data/testdata/jsonschemas/`

Example schema (`users-list.json`):

```json
{
  "$schema": "http://json-schema.org/draft-07/schema#",
  "type": "object",
  "required": ["page", "data"],
  "properties": {
    "page": { "type": "integer" },
    "data": {
      "type": "array",
      "items": {
        "type": "object",
        "required": ["id", "email", "first_name"],
        "properties": {
          "id": { "type": "integer" },
          "email": { "type": "string", "format": "email" },
          "first_name": { "type": "string" }
        }
      }
    }
  }
}
```

## Supported Schema Versions

| Version String | JSON Schema Draft |
|---------------|-------------------|
| `V4` | Draft 4 |
| `V6` | Draft 6 |
| `V7` | Draft 7 |
| `V201909` | 2019-09 |
| `V202012` | 2020-12 |

## In Feature Files

```gherkin
Then the response matches the "users-list" JSON schema
```

The `ApiValidatorSteps` step calls `checkResponseJsonSchema` with version `V7`.
