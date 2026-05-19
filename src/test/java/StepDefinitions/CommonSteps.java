package StepDefinitions;

import io.cucumber.java.en.Given;
import io.qameta.allure.Allure;

public class CommonSteps {

    @Given("the test ID is {string}")
    public void theTestIdIs(String id) {
        Allure.tms(id, id);
    }
}
