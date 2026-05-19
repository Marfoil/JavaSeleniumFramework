package StepDefinitions.API;

import core.TestContext;
import helpers.JsonSchemaValidatorHelper;
import io.cucumber.java.en.Then;

public class ApiValidatorSteps {

    private final TestContext testContext;

    public ApiValidatorSteps(TestContext testContext) {
        this.testContext = testContext;
    }

    @Then("the response matches the {string} JSON schema")
    public void theResponseMatchesTheJsonSchema(String schemaName) throws Exception {
        JsonSchemaValidatorHelper.checkResponseJsonSchema(testContext.getLastResponseBody(), schemaName, "V7");
    }
}
