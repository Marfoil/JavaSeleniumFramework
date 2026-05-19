---
title: Configuration
nav_order: 3
---

# Configuration

All framework configuration lives in `src/configurations/Configuration.json`.

## Full Schema

```json
{
  "localExecution": true,
  "configurations": [
    {
      "tag": "Web",
      "baseUrl": "https://www.saucedemo.com/",
      "selenoidUri": "http://localhost:4444/wd/hub",
      "webDriverType": "local",
      "browser": "Chrome",
      "browserVersion": "",
      "resolution": "1920x1080",
      "deleteEvidencesForPassedTests": true,
      "downloadDataPath": "target/downloads",
      "outputDataPath": "target/outputData",
      "capabilities": []
    },
    {
      "tag": "API",
      "capabilities": [
        {
          "apiType": "USERS",
          "baseUrl": "https://reqres.in/api/"
        }
      ]
    }
  ],
  "evidencesFolder": "target/evidences"
}
```

## Field Reference

### Root Level

| Field | Type | Description |
|-------|------|-------------|
| `localExecution` | boolean | `true` for local, `false` for CI/remote |
| `configurations` | array | List of driver configurations (Web, API) |
| `evidencesFolder` | string | Directory for screenshots and logs |

### Web Configuration (`tag: "Web"`)

| Field | Type | Default | Description |
|-------|------|---------|-------------|
| `baseUrl` | string | -- | Application URL to test |
| `selenoidUri` | string | -- | Selenoid hub URL (remote execution) |
| `webDriverType` | string | `local` | `local` or `selenoid` |
| `browser` | string | `Chrome` | Default browser: Chrome, Firefox, or Edge |
| `browserVersion` | string | `""` | Browser version (empty = latest) |
| `resolution` | string | `1920x1080` | Screen resolution |
| `deleteEvidencesForPassedTests` | boolean | `true` | Clean up evidence files for passing tests |
| `downloadDataPath` | string | -- | Browser download directory |
| `outputDataPath` | string | -- | Test output directory |

### API Configuration (`tag: "API"`)

| Field | Type | Description |
|-------|------|-------------|
| `capabilities` | array | List of API endpoints |
| `capabilities[].apiType` | string | Enum key (e.g., `USERS`, `POSTS`) |
| `capabilities[].baseUrl` | string | Base URL for the API |

## System Property Overrides

These override Configuration.json values at runtime:

| Property | Example | Overrides |
|----------|---------|-----------|
| `-Dbrowser` | `-Dbrowser=Firefox` | `browser` field |
| `-DbrowserVersion` | `-DbrowserVersion=120` | `browserVersion` field |
| `-Dresolution` | `-Dresolution=1280x768` | `resolution` field |

## Adding a New API Endpoint

1. Add an entry to `ApiTypeEnum.java`:

   ```java
   public enum ApiTypeEnum {
       USERS,
       POSTS,
       MY_NEW_API  // Add this
   }
   ```

2. Add the capability to Configuration.json:

   ```json
   {
     "apiType": "MY_NEW_API",
     "baseUrl": "https://api.example.com/v1/"
   }
   ```

3. Create a resource class extending `ResourceBase`:

   ```java
   public class MyNewResource extends ResourceBase {
       private static String getBaseUrl() {
           return ConfigFileReader.getApiBaseUrl(ApiTypeEnum.MY_NEW_API);
       }
   }
   ```
