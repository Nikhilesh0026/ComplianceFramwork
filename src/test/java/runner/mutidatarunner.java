package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;



	
	@CucumberOptions(
			
			
			features = {"src/test/resources/featureFolder/mutidata.feature"},
			
			glue = {"ComplianceStepdefination"}, 

			plugin = {"pretty"} 
		
			
			)
			public class mutidatarunner  extends AbstractTestNGCucumberTests {
			
			
	
	
}
