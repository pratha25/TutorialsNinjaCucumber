package stepDefinitions;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"stepDefinitions","hooks"},
    plugin = {
        "pretty",
        "html:target/htmlreports/report.html"
    }
)
public class RunTest extends AbstractTestNGCucumberTests {

}