package hook;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class myhook {

	
	@Before("@sanity")
	public void beforehook()
	{
		
		System.out.println("Before hook is excuting");
	}
     
	
	@After("functional")
	public void afterhook()
	
	{
		System.out.println("after hook is excuting");
	}
	
}
