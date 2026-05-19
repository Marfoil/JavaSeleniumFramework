package StepDefinitions.Web;

import core.TestContext;
import core.pageobjectmodel.examples.LoginPage;
import core.pageobjectmodel.examples.ProductsPage;
import helpers.ConfigFileReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginSteps {

    private final TestContext testContext;
    private LoginPage loginPage;
    private ProductsPage productsPage;

    public LoginSteps(TestContext testContext) {
        this.testContext = testContext;
    }

    @Given("the user navigates to the login page")
    public void theUserNavigatesToTheLoginPage() {
        loginPage = new LoginPage(testContext.webDriverManager.getDriver());
    }

    @When("the user logs in with username {string} and password {string}")
    public void theUserLogsInWithCredentials(String username, String password) {
        loginPage.login(username, password);
    }

    @Given("the user is logged in as {string}")
    public void theUserIsLoggedInAs(String username) {
        loginPage = new LoginPage(testContext.webDriverManager.getDriver());
        loginPage.login(username, "secret_sauce");
        productsPage = new ProductsPage(testContext.webDriverManager.getDriver());
    }

    @Then("the user is redirected to the products page")
    public void theUserIsRedirectedToTheProductsPage() {
        productsPage = new ProductsPage(testContext.webDriverManager.getDriver());
        assertThat(productsPage.isPageDisplayed())
                .withFailMessage("Expected to be on the Products page")
                .isTrue();
    }

    @Then("an error message {string} is displayed")
    public void anErrorMessageIsDisplayed(String expectedMessage) {
        assertThat(loginPage.isErrorMessageDisplayed())
                .withFailMessage("Expected error message to be displayed")
                .isTrue();
        assertThat(loginPage.getErrorMessageText()).contains(expectedMessage);
    }
}
