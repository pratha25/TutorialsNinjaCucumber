package stepDefinitions;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)

@CucumberOptions(
//features = "src/test/resources/features",
features = "src/test/resources/features",
glue = {"stepDefinitions","hooks"},
plugin = {
"pretty",
"html:target/htmlreports/report.html"
}
)

public class TestRunner {

}