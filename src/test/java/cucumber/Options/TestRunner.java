package cucumber.Options;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/resources/feature",plugin = "json:target/jsonReports/cucumber_report.json" ,glue= {"stepDefination"},tags = "@DeleteAPI")
public class TestRunner {

}
