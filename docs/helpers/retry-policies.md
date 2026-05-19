---
title: RetryPolicies
parent: Helpers
nav_order: 1
---

# RetryPolicies

Retry and timeout utilities built on the [Failsafe](https://failsafe.dev/) library. Used extensively by `PageBase` for resilient element interaction.

**Location:** `src/main/java/helpers/RetryPolicies.java`

## Basic Retry

```java
// 5 retries, 1-second delay (defaults)
RetryPolicies.executeActionWithRetries(() -> {
    element.click();
});

// Custom retry count
RetryPolicies.executeActionWithRetries(() -> {
    element.click();
}, 10);

// Custom retries and delay
RetryPolicies.executeActionWithRetries(() -> {
    element.click();
}, 10, 2); // 10 retries, 2-second delay
```

## Retry with Fallback

Execute a fallback action on each failure before retrying:

```java
// Scroll to element on failure, then retry click
RetryPolicies.executeActionWithRetries(
    () -> element.click(),           // Primary action
    () -> scrollToElement(element)   // Fallback on failure
);

// With custom retries
RetryPolicies.executeActionWithRetries(
    () -> element.click(),
    () -> scrollToBottom(),
    10  // retries
);

// Full control
RetryPolicies.executeActionWithRetries(
    () -> element.click(),
    () -> scrollToBottom(),
    10,  // retries
    2    // delay seconds
);
```

## Timeout Execution

Execute an action repeatedly until it succeeds or the timeout expires:

```java
// Timeout in minutes
RetryPolicies.executeActionWithTimeout(() -> {
    assertThat(element.getText()).isEqualTo("Ready");
}, 5); // 5-minute timeout

// Timeout in milliseconds
RetryPolicies.executeActionWithTimeout(() -> {
    assertThat(element.isDisplayed()).isTrue();
}, 30000L); // 30-second timeout
```

Retries continuously with no fixed delay. Throws the last exception if timeout expires.

## Method Reference

| Method | Retries | Delay | Fallback |
|--------|---------|-------|----------|
| `executeActionWithRetries(Runnable)` | 5 | 1s | No |
| `executeActionWithRetries(Runnable, int)` | Custom | 1s | No |
| `executeActionWithRetries(Runnable, int, int)` | Custom | Custom | No |
| `executeActionWithRetries(Runnable, Runnable)` | 5 | 1s | Yes |
| `executeActionWithRetries(Runnable, Runnable, int)` | Custom | 1s | Yes |
| `executeActionWithRetries(Runnable, Runnable, int, int)` | Custom | Custom | Yes |
| `executeActionWithTimeout(Runnable, int)` | Until timeout | None | No |
| `executeActionWithTimeout(Runnable, long)` | Until timeout | None | No |
