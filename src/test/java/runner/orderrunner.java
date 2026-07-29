
package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;

import io.cucumber.testng.CucumberOptions;



	
@CucumberOptions(
		  
		  features = {"src/test/resources/featureFolder/orderfile.feature"},
		  
		  glue = {"ComplianceStepdefination", "hook"},
		  
		  plugin = {"pretty"},
		  
		  tags = "@sanity"
		  )

		public class orderrunner extends AbstractTestNGCucumberTests{

		}

		
	
