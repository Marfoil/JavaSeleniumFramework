package core.apiresources;

import com.google.common.net.HttpHeaders;
import org.apache.http.HttpEntity;
import org.apache.http.NameValuePair;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.client.methods.RequestBuilder;
import org.apache.http.conn.ssl.NoopHostnameVerifier;
import org.apache.http.conn.ssl.TrustAllStrategy;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.entity.mime.MultipartEntityBuilder;
import org.apache.http.entity.mime.content.FileBody;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.ssl.SSLContextBuilder;
import org.apache.http.util.EntityUtils;

import java.io.File;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.AbstractMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class ResourceBase {

    protected static CloseableHttpClient client = null;

    static {
        try {
            client = HttpClients
                    .custom()
                    .setSSLContext(new SSLContextBuilder().loadTrustMaterial(null, TrustAllStrategy.INSTANCE).build())
                    .setSSLHostnameVerifier(NoopHostnameVerifier.INSTANCE)
                    .setDefaultRequestConfig(RequestConfig.custom().setConnectTimeout(30 * 1000).build())
                    .build();
        } catch (NoSuchAlgorithmException | KeyManagementException | KeyStoreException e) {
            e.printStackTrace();
        }
    }

    public static HttpEntity getEntity(CloseableHttpResponse response) {
        return response.getEntity();
    }

    public static String getBody(CloseableHttpResponse response) throws IOException {
        var entity = response.getEntity();
        String responseBody = "";
        if (entity != null) {
            responseBody = EntityUtils.toString(entity, "UTF-8");
        }
        return responseBody;
    }

    public static int getStatusCode(CloseableHttpResponse response) {
        return response.getStatusLine().getStatusCode();
    }

    protected static Map.Entry<String, CloseableHttpResponse> executeGetRequest(String endpoint, String bearerToken) throws IOException {
        return executeGetRequest(endpoint, "", null, ContentType.APPLICATION_JSON, bearerToken);
    }

    protected static Map.Entry<String, CloseableHttpResponse> executeGetRequest(String endpoint, String body, Map<String, String> headerList, String bearerToken) throws IOException {
        return executeGetRequest(endpoint, body, headerList, ContentType.APPLICATION_JSON, bearerToken);
    }

    protected static Map.Entry<String, CloseableHttpResponse> executeGetRequest(String endpoint, String body, Map<String, String> headerList, ContentType contentType, String bearerToken) throws IOException {
        RequestBuilder request = RequestBuilder.get(endpoint);

        if (headerList != null) {
            for (Map.Entry<String, String> header : headerList.entrySet()) {
                request.setHeader(header.getKey(), header.getValue());
            }
        }

        HttpEntity bodyEntity = new StringEntity(body, contentType);
        request.setEntity(bodyEntity);

        return generateReturnObject(request, client.execute(createRequestFromBuilder(request, bearerToken)));
    }

    protected static Map.Entry<String, CloseableHttpResponse> executePostRequest(String endpoint, String bearerToken) throws IOException {
        return executePostRequest(endpoint, "", null, ContentType.APPLICATION_JSON, bearerToken);
    }

    protected static Map.Entry<String, CloseableHttpResponse> executePostRequest(String endpoint, String body, String bearerToken) throws IOException {
        return executePostRequest(endpoint, body, null, ContentType.APPLICATION_JSON, bearerToken);
    }

    protected static Map.Entry<String, CloseableHttpResponse> executePostRequest(String endpoint, String body, Map<String, String> headerList, String bearerToken) throws IOException {
        return executePostRequest(endpoint, body, headerList, ContentType.APPLICATION_JSON, bearerToken);
    }

    protected static Map.Entry<String, CloseableHttpResponse> executePostRequest(String endpoint, Map<String, String> headerList, File file, String bearerToken) throws IOException {
        RequestBuilder request = RequestBuilder.post(endpoint);

        MultipartEntityBuilder builder = MultipartEntityBuilder.create();
        FileBody fileBody = new FileBody(file);
        builder.addPart("file", fileBody);

        if (headerList != null) {
            for (Map.Entry<String, String> header : headerList.entrySet()) {
                request.setHeader(header.getKey(), header.getValue());
            }
        }

        request.setEntity(builder.build());
        return generateReturnObject(request, client.execute(createRequestFromBuilder(request, "", bearerToken)));
    }

    protected static Map.Entry<String, CloseableHttpResponse> executePostRequest(String endpoint, Map<String, String> headerList, File file, Map<String, String> bodyList, String bearerToken) throws IOException {
        RequestBuilder request = RequestBuilder.post(endpoint);

        MultipartEntityBuilder builder = MultipartEntityBuilder.create();
        FileBody fileBody = new FileBody(file);
        builder.addPart("file", fileBody);

        if (headerList != null) {
            for (Map.Entry<String, String> header : headerList.entrySet()) {
                request.setHeader(header.getKey(), header.getValue());
            }
        }
        if (bodyList != null) {
            for (Map.Entry<String, String> body : bodyList.entrySet()) {
                builder.addTextBody(body.getKey(), body.getValue());
            }
        }

        request.setEntity(builder.build());
        return generateReturnObject(request, client.execute(createRequestFromBuilder(request, "", bearerToken)));
    }

    protected static Map.Entry<String, CloseableHttpResponse> executePostRequest(String endpoint, String body, Map<String, String> headerList, ContentType contentType, String bearerToken) throws IOException {
        RequestBuilder request = RequestBuilder.post(endpoint);

        if (headerList != null) {
            for (Map.Entry<String, String> header : headerList.entrySet()) {
                request.setHeader(header.getKey(), header.getValue());
            }
        }

        if (body != null) {
            HttpEntity bodyEntity = new StringEntity(body, contentType);
            request.setEntity(bodyEntity);
        }

        return generateReturnObject(request, client.execute(createRequestFromBuilder(request, bearerToken)));
    }

    protected static Map.Entry<String, CloseableHttpResponse> executePostRequest(String endpoint, List<NameValuePair> body, Map<String, String> headerList, String bearerToken) throws IOException {
        RequestBuilder request = RequestBuilder.post(endpoint);

        if (headerList != null) {
            for (Map.Entry<String, String> header : headerList.entrySet()) {
                request.setHeader(header.getKey(), header.getValue());
            }
        }

        request.setEntity(new UrlEncodedFormEntity(body));

        return generateReturnObject(request, client.execute(createRequestFromBuilder(request, ContentType.APPLICATION_FORM_URLENCODED, bearerToken)));
    }

    protected static Map.Entry<String, CloseableHttpResponse> executePatchRequest(String endpoint, String bearerToken) throws IOException {
        return executePatchRequest(endpoint, "", bearerToken);
    }

    protected static Map.Entry<String, CloseableHttpResponse> executePatchRequest(String endpoint, String body, String bearerToken) throws IOException {
        RequestBuilder request = RequestBuilder.patch(endpoint);
        HttpEntity bodyEntity = new StringEntity(body, ContentType.APPLICATION_JSON);
        request.setEntity(bodyEntity);

        return generateReturnObject(request, client.execute(createRequestFromBuilder(request, bearerToken)));
    }

    protected static Map.Entry<String, CloseableHttpResponse> executePutRequest(String endpoint, String bearerToken) throws IOException {
        return executePutRequest(endpoint, "", bearerToken);
    }

    protected static Map.Entry<String, CloseableHttpResponse> executePutRequest(String endpoint, String body, String bearerToken) throws IOException {
        RequestBuilder request = RequestBuilder.put(endpoint);
        HttpEntity bodyEntity = new StringEntity(body, ContentType.APPLICATION_JSON);
        request.setEntity(bodyEntity);

        return generateReturnObject(request, client.execute(createRequestFromBuilder(request, bearerToken)));
    }

    protected static Map.Entry<String, CloseableHttpResponse> executeDeleteRequest(String endpoint, String bearerToken) throws IOException {
        return executeDeleteRequest(endpoint, "", null, ContentType.APPLICATION_JSON, bearerToken);
    }

    protected static Map.Entry<String, CloseableHttpResponse> executeDeleteRequest(String endpoint, String body, String bearerToken) throws IOException {
        return executeDeleteRequest(endpoint, body, null, ContentType.APPLICATION_JSON, bearerToken);
    }

    protected static Map.Entry<String, CloseableHttpResponse> executeDeleteRequest(String endpoint, String body, Map<String, String> headerList, ContentType contentType, String bearerToken) throws IOException {
        RequestBuilder request = RequestBuilder.delete(endpoint);

        if (headerList != null) {
            for (Map.Entry<String, String> header : headerList.entrySet()) {
                request.setHeader(header.getKey(), header.getValue());
            }
        }

        HttpEntity bodyEntity = new StringEntity(body, contentType);
        request.setEntity(bodyEntity);

        return generateReturnObject(request, client.execute(createRequestFromBuilder(request, bearerToken)));
    }

    protected static String createEndpoint(String endpoint) {
        return endpoint;
    }

    private static HttpUriRequest createRequestFromBuilder(RequestBuilder requestBuilder, String bearerToken) {
        return createRequestFromBuilder(requestBuilder, ContentType.APPLICATION_JSON, bearerToken);
    }

    private static HttpUriRequest createRequestFromBuilder(RequestBuilder requestBuilder, ContentType contentType, String bearerToken) {
        return createRequestFromBuilder(requestBuilder, contentType.toString(), bearerToken);
    }

    private static HttpUriRequest createRequestFromBuilder(RequestBuilder requestBuilder, String contentType, String bearerToken) {
        if (contentType != null && !Objects.equals(contentType, "")) {
            requestBuilder.setHeader(HttpHeaders.CONTENT_TYPE, contentType);
        }

        if (bearerToken != null && !Objects.equals(bearerToken, "")) {
            requestBuilder.setHeader(HttpHeaders.AUTHORIZATION, "Bearer " + bearerToken);
        }

        return requestBuilder.build();
    }

    private static Map.Entry<String, CloseableHttpResponse> generateReturnObject(RequestBuilder request, CloseableHttpResponse response) {
        return new AbstractMap.SimpleEntry<>(request.getUri().toString(), response);
    }
}
