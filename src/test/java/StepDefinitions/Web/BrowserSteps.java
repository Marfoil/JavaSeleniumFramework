package StepDefinitions.Web;

import core.TestContext;
import core.drivermanager.WebDriverManager;
import data.enums.drivers.BrowserTypeEnum;
import data.models.ScenarioConfiguration;
import helpers.EvidencesHelper;
import io.cucumber.java.en.Given;

import java.io.IOException;

public class BrowserSteps {

    private final TestContext testContext;

    public BrowserSteps(TestContext testContext) {
        this.testContext = testContext;
    }

    @Given("the test runs on {string} version {string} at {string}")
    public void theTestRunsOnBrowser(String browser, String version, String resolution) throws IOException {
        String browserVersion = version.equalsIgnoreCase("Latest") ? "" : version;

        ScenarioConfiguration config = ScenarioConfiguration.builder()
                .browserType(BrowserTypeEnum.valueOf(browser.toUpperCase()))
                .browserVersion(browserVersion)
                .resolution(resolution)
                .testName(testContext.id)
                .build();

        WebDriverManager webDriverManager = new WebDriverManager();
        webDriverManager.createDriverSession(config);
        testContext.setWebDriverManager(webDriverManager);

        EvidencesHelper evidencesHelper = new EvidencesHelper();
        evidencesHelper.createTestExecutionDetailsLogFile(testContext.id);
        testContext.setEvidencesHelper(evidencesHelper);
    }
}
