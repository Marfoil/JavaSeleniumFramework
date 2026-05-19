package core.apiresources.examples;

import core.apiresources.ResourceBase;
import data.enums.drivers.ApiTypeEnum;
import helpers.ConfigFileReader;
import org.apache.http.client.methods.CloseableHttpResponse;

import java.io.IOException;
import java.util.Map;

public class UsersResource extends ResourceBase {

    private static String getBaseUrl() {
        return ConfigFileReader.getApiBaseUrl(ApiTypeEnum.USERS);
    }

    public static Map.Entry<String, CloseableHttpResponse> getUsers(int page, String bearerToken) throws IOException {
        String endpoint = getBaseUrl() + "users?page=" + page;
        return executeGetRequest(endpoint, bearerToken);
    }

    public static Map.Entry<String, CloseableHttpResponse> getUserById(int userId, String bearerToken) throws IOException {
        String endpoint = getBaseUrl() + "users/" + userId;
        return executeGetRequest(endpoint, bearerToken);
    }

    public static Map.Entry<String, CloseableHttpResponse> createUser(String body, String bearerToken) throws IOException {
        String endpoint = getBaseUrl() + "users";
        return executePostRequest(endpoint, body, bearerToken);
    }

    public static Map.Entry<String, CloseableHttpResponse> updateUser(int userId, String body, String bearerToken) throws IOException {
        String endpoint = getBaseUrl() + "users/" + userId;
        return executePutRequest(endpoint, body, bearerToken);
    }

    public static Map.Entry<String, CloseableHttpResponse> deleteUser(int userId, String bearerToken) throws IOException {
        String endpoint = getBaseUrl() + "users/" + userId;
        return executeDeleteRequest(endpoint, bearerToken);
    }
}
