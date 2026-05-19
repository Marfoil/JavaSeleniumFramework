package StepDefinitions;

import core.TestContext;
import core.drivermanager.WebDriverManager;
import data.enums.drivers.BrowserTypeEnum;
import data.models.ScenarioConfiguration;
import helpers.ConfigFileReader;
import helpers.EvidencesHelper;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.ByteArrayInputStream;
import java.io.IOException;

public class Hooks {

    private final TestContext testContext;

    public Hooks(TestContext testContext) {
        this.testContext = testContext;
    }

    @BeforeAll
    public static void beforeAll() {
        ConfigFileReader.readConfiguration();
        EvidencesHelper.writeAllureEnvironmentFile();
    }

    @AfterStep(value = "@Web")
    public void afterWebStep(Scenario scenario) {
        if (scenario.isFailed() && testContext.webDriverManager != null) {
            attachScreenshot(scenario);
        }
    }

    @After(value = "@Web", order = 1)
    public void afterWebScenario(Scenario scenario) {
        if (scenario.isFailed() && testContext.webDriverManager != null) {
            attachScreenshot(scenario);
        }
        if (testContext.webDriverManager != null) {
            testContext.webDriverManager.closeDriverSession();
        }
    }

    @After(value = "@API", order = 1)
    public void afterApiScenario(Scenario scenario) {
        testContext.resetUserBearerTokenValues();
    }

    private void attachScreenshot(Scenario scenario) {
        try {
            byte[] screenshot = ((TakesScreenshot) testContext.webDriverManager.getDriver())
                    .getScreenshotAs(OutputType.BYTES);
            byte[] jpgScreenshot = EvidencesHelper.pngBytesToJpgBytes(screenshot);
            Allure.addAttachment("Screenshot - " + scenario.getName(),
                    "image/jpeg", new ByteArrayInputStream(jpgScreenshot), ".jpg");
        } catch (Exception e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
        }
    }
}
