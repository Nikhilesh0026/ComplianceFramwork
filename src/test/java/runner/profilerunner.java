package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;

import io.cucumber.testng.CucumberOptions;

public class profilerunner {

	
	@CucumberOptions( 

			 

			features = {"src/test/resources/featureFolder/profile.feature"}, 

			
			glue = {"ComplianceStepdefination"},

			plugin =   {"pretty"}

			) 

			 

			public class LoginRunner extends  AbstractTestNGCucumberTests{ 

			 

			} 
}
