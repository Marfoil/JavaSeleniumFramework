---
title: Browser Configuration
nav_order: 4
---

# Browser Configuration

## How It Works

1. Feature files define browser/version/resolution in the **Examples table**
2. The step `Given the test runs on "<Browser>" version "<Version>" at "<Resolution>"` receives these values
3. `BrowserSteps` passes them to `WebDriverManager` which creates the driver session
4. The `RunCucumberTests` DataProvider filters scenarios by `-Dbrowser` system property

## Examples Table Pattern

```gherkin
Scenario Outline: My test [<Browser>-<Version>-<Resolution>]
  Given the test ID is "<ID>"
  And the test runs on "<Browser>" version "<Version>" at "<Resolution>"
  And the user navigates to the login page
  ...
  Examples:
    | ID       | Browser | Version | Resolution |
    | TEST-001 | Chrome  | Latest  | 1920x1080  |
    | TEST-001 | Firefox | Latest  | 1920x1080  |
    | TEST-001 | Edge    | Latest  | 1280x768   |
```

Each row generates a separate test execution. Adding a browser = adding a row.

## Browser Filtering

Filter which browser scenarios run using `-Dbrowser`:

```bash
# Only Chrome scenarios
mvn clean test -Dbrowser=Chrome

# Only Firefox scenarios
mvn clean test -Dbrowser=Firefox

# All browsers (no filter)
mvn clean test
```

The filtering happens in `RunCucumberTests.scenarios()` -- it checks if the scenario name contains `[Chrome` / `[Firefox` / etc.

## Local Execution

Set `"webDriverType": "local"` in Configuration.json. The framework uses Selenium's built-in driver management (no need for manual chromedriver downloads with Selenium 4.23+).

### Chrome Options
- Accept insecure certificates
- Disable search engine choice screen
- Configure download directory
- Clipboard access enabled

### Firefox Options
- Accept insecure certificates
- Custom download directory
- Disabled PDF.js (allows PDF download)
- MIME type configuration for file downloads

### Edge Options
- Accept insecure certificates
- Experimental preferences for downloads

## Selenoid (Remote Execution)

Set `"webDriverType": "selenoid"` and configure `"selenoidUri"`.

### Selenoid Features
- Configurable browser version
- Custom screen resolution
- VNC remote access (for debugging)
- Video recording per session
- 10-minute session timeout
- Performance logging (Chrome)

### Setup

1. Install Selenoid: [aerokube.com/selenoid](https://aerokube.com/selenoid/)
2. Start with desired browsers configured
3. Update Configuration.json:

```json
{
  "webDriverType": "selenoid",
  "selenoidUri": "http://localhost:4444/wd/hub",
  "browserVersion": "120"
}
```

### Selenoid Options Set Per Session

| Option | Value |
|--------|-------|
| `browserVersion` | From Examples table |
| `screenResolution` | From Examples table + `x24` depth |
| `enableVNC` | `true` |
| `enableVideo` | `true` |
| `videoName` | `{testName}.mp4` |
| `sessionTimeout` | `10m` |

## Resolution Handling

Resolution is passed from the Examples table as a string (e.g., `1920x1080`). For Selenoid, it appends color depth (`x24`) automatically.

For local execution, the window is maximized regardless of the resolution value (Selenium's `window().maximize()`).
