package TestRunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = ".//Features//OrangeHRM.feature",
        glue = "stepDefinitions",
        tags = "@Regression",
        dryRun = false,
        plugin = {"pretty", "html:test-output/CucumberReport.html"},
        monochrome = true
)
public class TestRunner {

}
