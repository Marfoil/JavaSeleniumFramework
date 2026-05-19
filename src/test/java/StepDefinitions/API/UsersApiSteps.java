package StepDefinitions.API;

import core.TestContext;
import core.apiresources.examples.UsersResource;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.json.JSONObject;

import static org.assertj.core.api.Assertions.assertThat;

public class UsersApiSteps {

    private final TestContext testContext;

    public UsersApiSteps(TestContext testContext) {
        this.testContext = testContext;
    }

    @When("the user sends a GET request to the users endpoint with page {string}")
    public void sendGetUsersRequest(String page) throws Exception {
        testContext.setLastResponse(UsersResource.getUsers(Integer.parseInt(page), testContext.getUserBearerToken()));
    }

    @When("the user sends a GET request to user with id {string}")
    public void sendGetUserByIdRequest(String userId) throws Exception {
        testContext.setLastResponse(UsersResource.getUserById(Integer.parseInt(userId), testContext.getUserBearerToken()));
    }

    @When("the user sends a POST request to create user with name {string} and job {string}")
    public void sendPostCreateUser(String name, String job) throws Exception {
        JSONObject body = new JSONObject();
        body.put("name", name);
        body.put("job", job);
        testContext.setLastResponse(UsersResource.createUser(body.toString(), testContext.getUserBearerToken()));
    }

    @When("the user sends a PUT request to update user {string} with name {string} and job {string}")
    public void sendPutUpdateUser(String userId, String name, String job) throws Exception {
        JSONObject body = new JSONObject();
        body.put("name", name);
        body.put("job", job);
        testContext.setLastResponse(UsersResource.updateUser(Integer.parseInt(userId), body.toString(), testContext.getUserBearerToken()));
    }

    @When("the user sends a DELETE request to user with id {string}")
    public void sendDeleteUser(String userId) throws Exception {
        testContext.setLastResponse(UsersResource.deleteUser(Integer.parseInt(userId), testContext.getUserBearerToken()));
    }

    @Then("the response status code is {int}")
    public void theResponseStatusCodeIs(int expectedStatusCode) {
        assertThat(testContext.getLastResponseStatusCode())
                .withFailMessage("Expected status code %d but got %d", expectedStatusCode, testContext.getLastResponseStatusCode())
                .isEqualTo(expectedStatusCode);
    }

    @Then("the response body contains {string}")
    public void theResponseBodyContains(String expectedContent) {
        assertThat(testContext.getLastResponseBody())
                .withFailMessage("Expected response body to contain '%s'", expectedContent)
                .contains(expectedContent);
    }

    @Then("the response contains a list of users")
    public void theResponseContainsAListOfUsers() {
        JSONObject response = new JSONObject(testContext.getLastResponseBody());
        assertThat(response.has("data")).isTrue();
        assertThat(response.getJSONArray("data").length()).isGreaterThan(0);
    }
}
