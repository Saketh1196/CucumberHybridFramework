package runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/resources/Features", glue = {"StepDefinitions","hooks"}, publish=true,monochrome = true, plugin = {
		"pretty", "html:target/HtmlReports/HtmlReports.html",
		"json:target/JsonReports/report.json",
		"junit:target/JUnitReports/report.xml"})

public class TestRunner {

}
