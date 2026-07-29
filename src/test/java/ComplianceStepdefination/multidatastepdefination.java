package ComplianceStepdefination;

import java.util.List;
import java.util.Map;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class multidatastepdefination {

	
	@Given("user is at the accounts page")
	public void user_is_at_the_accounts_page() {
	    // Write code here that turns the phrase above into concrete actions
	   System.out.println("useraccountspage");
	}
	@When("user enters the following data")
	public void user_enters_the_following_data(io.cucumber.datatable.DataTable dataTable) {
	List<List<String>> allData = dataTable.asLists();
//		
//		List<String> firstrow = allData.get(0);
//		
//		///System.out.println(firstrow);
//		
//		String emailAddress = firstrow.get(2); 
//
//		System.out.println(emailAddress); 
//
//		 
//		
//     List<String> secondrow = allData.get(1);
//		
//		///System.out.println(secondrow);
//		
//		String emailAddress2 = secondrow.get(2); 
//
//		System.out.println(emailAddress2);
//		 
//		 List<String> Thirdrow = allData.get(2);
//		 
//		 String emailaddress3 = Thirdrow.get(2);
//		 
//		 System.out.println(emailaddress3);
		 
		
//		 List<Map<String, String>> mapData = dataTable.asMaps(); 
//		  
//		 Map<String, String> firstIndex = mapData.get(1); 
//		  
//		 String lastname = firstIndex.get("lastname"); 
//		  
//		 System.out.println(lastname); 
//	  
//
//		 Map<String, String> zerothIndexRow = mapData.get(0); 	  
//
//		 String emailValue = zerothIndexRow.get("email"); 	  
//
//		 System.out.println(emailValue); 
			
		 
		 for (int i=0; i<allData.size(); i++)
		 {
			 
			 List<String> Firstrow = allData.get(i);
			 
			 String email = Firstrow.get(2);
			 
			 System.out.println(email);
		 }
	}
	@When("user clicks on submit button")
	public void user_clicks_on_submit_button() {
	    // Write code here that turns the phrase above into concrete actions
	   System.out.println("submit button");
	}
	@Then("user should get confirmation message")
	public void user_should_get_confirmation_message() {
	    // Write code here that turns the phrase above into concrete actions
	   System.out.println("confirmation message");
	}
}
