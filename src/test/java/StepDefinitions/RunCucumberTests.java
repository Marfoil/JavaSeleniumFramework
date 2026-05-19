package StepDefinitions;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

import java.util.Arrays;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = "StepDefinitions",
        plugin = {
                "pretty",
                "message:target/cucumber-report/cucumber-messages.ndjson",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        }
)
public class RunCucumberTests extends AbstractTestNGCucumberTests {
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        Object[][] allScenarios = super.scenarios();
        String browserFilter = System.getProperty("browser");

        if (browserFilter == null || browserFilter.isEmpty()) {
            return allScenarios;
        }

        return Arrays.stream(allScenarios)
                .filter(scenario -> scenario[0].toString().toLowerCase().contains("[" + browserFilter.toLowerCase()))
                .toArray(Object[][]::new);
    }
}
