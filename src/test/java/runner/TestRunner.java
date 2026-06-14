package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = { "src/test/resources/features/login.feature",
		"src/test/resources/features/admin.feature" },

		glue = { "stepdefinitions", "hooks" }, plugin = { "pretty", "html:target/report.html" }, monochrome = true)

public class TestRunner extends AbstractTestNGCucumberTests {

}
