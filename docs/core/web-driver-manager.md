---
title: WebDriverManager
parent: Core
nav_order: 3
---

# WebDriverManager

Manages the WebDriver lifecycle -- creating browser sessions, configuring options, and closing sessions.

**Location:** `src/main/java/core/drivermanager/WebDriverManager.java`

## Session Lifecycle

```java
// Create session
WebDriverManager wdm = new WebDriverManager();
wdm.createDriverSession(scenarioConfiguration);

// Use driver
WebDriver driver = wdm.getDriver();

// Close session
wdm.closeDriverSession();
```

## ScenarioConfiguration

```java
ScenarioConfiguration config = ScenarioConfiguration.builder()
    .browserType(BrowserTypeEnum.CHROME)
    .browserVersion("")           // Empty = latest
    .resolution("1920x1080")
    .testName("my_test_name")
    .build();
```

## Supported Browsers

| Browser | Local | Selenoid | Key Features |
|---------|-------|----------|--------------|
| Chrome | Yes | Yes | Performance logging, download prefs, clipboard |
| Firefox | Yes | Yes | Custom profile, download MIME types, PDF disabled |
| Edge | Yes | Yes | Experimental prefs, clipboard |

## Local Execution

All browsers configured with:
- Accept insecure certificates
- Unhandled prompt behavior: ignore
- Custom download directory from Configuration.json

### Chrome-Specific
- Disables search engine choice screen
- `--remote-allow-origins=*`

### Firefox-Specific
- Custom `FirefoxProfile` for downloads
- Never-ask MIME types for common file formats
- PDF.js disabled

## Selenoid Execution

Additional capabilities set per session:

| Capability | Description |
|------------|-------------|
| `browserVersion` | From ScenarioConfiguration |
| `screenResolution` | Resolution + `x24` color depth |
| `enableVNC` | Remote access for debugging |
| `enableVideo` | Records session video |
| `videoName` | `{testName}.mp4` |
| `sessionTimeout` | 10 minutes |
| `enableLog` | Disabled |

## Network Logs

```java
List<String> logs = wdm.getNetworkLogs();
// Returns: ["HTTP 200 - https://api.example.com/users", ...]
```

Captures `Network.responseReceived` events from Chrome DevTools Protocol. Available for Chrome only (uses performance logging).

## Getters

| Method | Returns |
|--------|---------|
| `getDriver()` | Active `WebDriver` instance |
| `getCurrentBrowserType()` | `BrowserTypeEnum` (CHROME/FIREFOX/EDGE) |
| `getWebDriverType()` | `WebDriverTypeEnum` (LOCAL/SELENOID) |
