---
title: TestContext
parent: Core
nav_order: 4
---

# TestContext

Shared state container injected into all step definitions via Cucumber's PicoContainer dependency injection. Holds the WebDriver, API responses, and authentication tokens for the current scenario.

**Location:** `src/main/java/core/TestContext.java`

## How It Works

Cucumber creates a new `TestContext` per scenario and injects it into every step definition class:

```java
public class MySteps {
    private final TestContext testContext;

    public MySteps(TestContext testContext) {
        this.testContext = testContext;
    }

    @When("the user does something")
    public void doSomething() {
        WebDriver driver = testContext.webDriverManager.getDriver();
        // ...
    }
}
```

## Fields

### Web Driver & Evidence

| Field | Type | Description |
|-------|------|-------------|
| `webDriverManager` | `WebDriverManager` | Active browser session |
| `evidencesHelper` | `EvidencesHelper` | Screenshot and log capture |
| `id` | `String` | UUID for this test session |

### API Response State

| Field | Type | Description |
|-------|------|-------------|
| `lastResponseBody` | `String` | Last HTTP response body |
| `lastRequestUrl` | `String` | Last HTTP request URL |
| `lastResponseStatusCode` | `int` | Last HTTP status code (-1 = no response) |
| `lastResponseInputStream` | `InputStream` | Response as stream (for binary) |
| `lastRequestType` | `Type` | Java type of last request |

### Authentication

| Field | Type | Default | Description |
|-------|------|---------|-------------|
| `userBearerToken` | `String` | `""` | Bearer token for API calls |
| `userRefreshToken` | `String` | `"default"` | Refresh token |

## Key Methods

### Store API Response

```java
// Store response body only
testContext.setLastResponse(apiResponse);

// Store as stream (for zip/binary)
testContext.setLastResponse(apiResponse, false);

// Store with type info
testContext.setLastResponse(apiResponse, MyType.class);
```

Automatically extracts status code, URL, and body from the response.

### Read API Response

```java
int status = testContext.getLastResponseStatusCode();
String body = testContext.getLastResponseBody();
String url = testContext.getLastRequestUrl();
```

### Authentication

```java
testContext.setUserBearerToken("eyJhbGci...");
testContext.setUserRefreshToken("refresh_token_value");

String token = testContext.getUserBearerToken();

testContext.resetUserBearerTokenValues(); // Clears both
```

### Reset

```java
testContext.resetLastResponse();          // Clear response data
testContext.resetUserBearerTokenValues(); // Clear auth tokens
```
