package ComplianceStepdefination;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class profilestepdefination {

	
//	@Given("I am at login page")
//	public void i_am_at_login_page() {
//	  System.out.println("login page");
//	}
//	@When("I enter username")
//	public void i_enter_username() {
//	  System.out.println("user name entered");
//	}
//	@When("I enter password")
//	public void i_enter_password() {
//	  System.out.println("password entered");
//	}
//	@When("I click on login button")
//	public void i_click_on_login_button() {
//	   System.out.println("click on login button");
//	}
//	@Then("I should be able to login")
//	public void i_should_be_able_to_login() {
//	  System.out.println("user should login");
//	}
	@Given("I have logged into the application {string}")
	public void i_have_logged_into_the_application(String Uname) {
	    // Write code here that turns the phrase above into concrete actions
	   // throw new io.cucumber.java.PendingException();
		System.out.println("Login application"+ Uname);
	}
	@Given("I am at the home page")
	public void i_am_at_the_home_page() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("Home page");
	}
	@When("I click on add button")
	public void i_click_on_add_button() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("click on add button");
	}
	@When("I enter details")
	public void i_enter_details() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("enter details");
	}
	@Then("Profile should get added")
	public void profile_should_get_added() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("profile added");
	}

	
	@When("I click on edit details")
	public void i_click_on_edit_details() {
	    // Write code here that turns the phrase above into concrete actions
	   System.out.println("edit profile");
	}
	@When("I update data")
	public void i_update_data() {
	    // Write code here that turns the phrase above into concrete actions
	   System.out.println("update");
	}
	@Then("Profile should get updated")
	public void profile_should_get_updated() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("profile updated");
	}

	        	

	
	
	@When("I click on delete button")
	public void i_click_on_delete_button() {
	    // Write code here that turns the phrase above into concrete actions
	   // throw new io.cucumber.java.PendingException();
		System.out.println( "click on deleted");
		
	}
	@Then("Profile should get deleted")
	public void profile_should_get_deleted() {
	    // Write code here that turns the phrase above into concrete actions
	   // throw new io.cucumber.java.PendingException();
		
		System.out.println("profile deleted");
	}

}
