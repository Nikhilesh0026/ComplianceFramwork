package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(tags ="@smoke",
    features = {"src/test/resources/featureFolder" },  // remove leading slash
    glue = {"ComplianceStepdefination"},
    plugin = {"pretty", "html:target/cucumber-report.html"},
    //monochrome = true
    publish = true
)   
public class complianceRunner extends AbstractTestNGCucumberTests {
}