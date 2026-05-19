---
title: ResourceBase
parent: Core
nav_order: 2
---

# ResourceBase

Base class for all REST API resource classes. Provides static HTTP methods, SSL handling, and a shared HTTP client.

**Location:** `src/main/java/core/apiresources/ResourceBase.java`

## Creating an API Resource

```java
public class UsersResource extends ResourceBase {

    private static String getBaseUrl() {
        return ConfigFileReader.getApiBaseUrl(ApiTypeEnum.USERS);
    }

    public static Map.Entry<String, CloseableHttpResponse> getUsers(int page, String bearerToken) throws IOException {
        String endpoint = getBaseUrl() + "users?page=" + page;
        return executeGetRequest(endpoint, bearerToken);
    }

    public static Map.Entry<String, CloseableHttpResponse> createUser(String body, String bearerToken) throws IOException {
        String endpoint = getBaseUrl() + "users";
        return executePostRequest(endpoint, body, bearerToken);
    }
}
```

## HTTP Client Configuration

- **SSL:** Trusts all certificates (TrustAllStrategy) -- suitable for test environments
- **Hostname Verification:** Disabled (NoopHostnameVerifier)
- **Connection Timeout:** 30 seconds
- **Client:** Shared static instance (thread-safe)

## Response Pattern

All execute methods return `Map.Entry<String, CloseableHttpResponse>`:
- **Key:** The request URL (for debugging)
- **Value:** The HTTP response

Use with `TestContext`:

```java
testContext.setLastResponse(UsersResource.getUsers(1, token));
// Now access:
testContext.getLastResponseStatusCode(); // 200
testContext.getLastResponseBody();       // JSON string
```

## HTTP Methods

### GET

```java
executeGetRequest(String endpoint, String bearerToken)
executeGetRequest(String endpoint, String body, Map<String, String> headers, String bearerToken)
executeGetRequest(String endpoint, String body, Map<String, String> headers, ContentType contentType, String bearerToken)
```

### POST

```java
executePostRequest(String endpoint, String bearerToken)
executePostRequest(String endpoint, String body, String bearerToken)
executePostRequest(String endpoint, String body, Map<String, String> headers, String bearerToken)
executePostRequest(String endpoint, String body, Map<String, String> headers, ContentType contentType, String bearerToken)
// File upload:
executePostRequest(String endpoint, Map<String, String> headers, File file, String bearerToken)
// File upload with form data:
executePostRequest(String endpoint, Map<String, String> headers, File file, Map<String, String> bodyList, String bearerToken)
```

### PUT

```java
executePutRequest(String endpoint, String bearerToken)
executePutRequest(String endpoint, String body, String bearerToken)
```

### PATCH

```java
executePatchRequest(String endpoint, String bearerToken)
executePatchRequest(String endpoint, String body, String bearerToken)
```

### DELETE

```java
executeDeleteRequest(String endpoint, String bearerToken)
executeDeleteRequest(String endpoint, String body, String bearerToken)
executeDeleteRequest(String endpoint, String body, Map<String, String> headers, ContentType contentType, String bearerToken)
```

## Response Helpers

```java
// Get response body as string
String body = ResourceBase.getBody(response);

// Get status code
int status = ResourceBase.getStatusCode(response);

// Get raw entity (for streams)
HttpEntity entity = ResourceBase.getEntity(response);
```

## Authentication

Pass `bearerToken` to any method. If non-empty, the `Authorization: Bearer {token}` header is added automatically.

Pass `""` (empty string) for unauthenticated requests.

## Custom Headers

```java
Map<String, String> headers = new HashMap<>();
headers.put("X-Custom-Header", "value");
headers.put("Accept", "application/xml");

executeGetRequest(endpoint, "", headers, bearerToken);
```

## File Upload

```java
File file = new File("/path/to/upload.pdf");
Map<String, String> headers = new HashMap<>();

executePostRequest(endpoint, headers, file, bearerToken);
```

Uses `MultipartEntityBuilder` with `FileBody` for multipart form uploads.
