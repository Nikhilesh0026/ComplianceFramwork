package ComplianceStepdefination;


import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import org.testng.Assert;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;



public class Compliancestepdefination  {
	
	static WebDriver driver;

	 @Given("User opens browser and enters URL")
	    public void user_opens_the_browser() {

		        // If NOT using WebDriverManager, set path manually
		    
		       driver = new ChromeDriver();
		       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		       driver.get("https://demorazorsign.practiceleague.com/");
		       driver.manage().window().maximize();
 
}
	 
	 @When("User enters username and password")
	 
		 public void User_enter_Cedentials()
		 {
			 driver.findElement(By.id("txtUserName")).sendKeys("syadav@practiceleague.com");
			 driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Jul@2026");
		 
}
	
       @And ("User clicks login button")
       
       public void click_login_button() throws InterruptedException
       {
    	  // Thread.sleep(2000);
    	   driver.findElement(By.xpath("//input[@value='Login']")).click();
    	  // driver.close();
    	   
       }

       @Then ("User should see dashboard")
        
       public void Navtigate_Compliance_Page() throws InterruptedException
       {
           String expectedUrl = "https://demorazorsign.practiceleague.com/"; // replace with your compliance page URL
           String actualUrl = driver.getCurrentUrl();

           // TestNG assertion
           Assert.assertEquals(actualUrl, expectedUrl, "Login failed or did not navigate to Compliance page");

           System.out.println("User Login successfully");

    	  
    	  // Thread.sleep(2000);
    	   //driver.quit();
       }

       @Then ("User should see Create Compliance page")
       public void Navigate_Create_compliance_page() throws InterruptedException
       {
    	   //Redirecting compliance page
    	   Thread.sleep(5000);
    	   driver.findElement(By.xpath("//div[@class='menuIcon']//div//img")).click();
    	   driver.findElement(By.xpath("//a[@class='complianceMenu']")).click();
    	   driver.findElement(By.xpath("//a[@class='dropDownMenu']")).click();
    	   driver.findElement(By.xpath("//a[@class='create']")).click();
    	   
    	     Thread.sleep(5000);
    	   
       }
         
@Then ("Create Compliance enter company name")


          public void create_compliance(DataTable dataTable) throws InterruptedException         {
//Select Compliance Type
	
	
	
	
	
	Actions actions = new Actions(driver);

	// press ARROW_DOWN and then ENTER
	
WebElement compliance =
driver.findElement(By.xpath("//input[@id='react-select-2-input']"));

List<Map<String, String>> mapData = dataTable.asMaps(); 
Map<String, String> firstIndex = mapData.get(0); 
String Companyname = firstIndex.get("Companyname"); 
compliance.click();
Thread.sleep(2000);
compliance.sendKeys(Companyname);
Thread.sleep(2000);
//driver.findElement(By.xpath("\"1) AMUDHA.S.\""));
actions.sendKeys(Keys.ARROW_DOWN)
.sendKeys(Keys.ENTER)
.build()
.perform();


//Select ComplianceType

Thread.sleep(3000);
WebElement compliancetype =
driver.findElement(By.xpath("//input[@id='react-select-3-input']"));
compliancetype.click();
Thread.sleep(2000);
compliancetype.sendKeys();
Thread.sleep(3000);
actions.sendKeys(Keys.ARROW_DOWN)
.sendKeys(Keys.ENTER)
.build()
.perform();
	      
	

//Select StatutoryCategory


WebElement StatutoryCategory =
driver.findElement(By.xpath("//input[@id='react-select-4-input']"));
StatutoryCategory.click();
Thread.sleep(2000);
StatutoryCategory.sendKeys();
Thread.sleep(3000);
actions.sendKeys(Keys.ARROW_DOWN)
.sendKeys(Keys.ENTER)
.build()
.perform();



// Compliance Name 

WebElement Compliancename = driver.findElement(By.xpath("//textarea[@id='textareaCmpName']"));
Compliancename.sendKeys();


// Compliance Severity

WebElement ComplianceSeverity =
driver.findElement(By.xpath("//input[@id='react-select-5-input']"));
ComplianceSeverity.click();
Thread.sleep(2000);
ComplianceSeverity.sendKeys();
Thread.sleep(3000);
actions.sendKeys(Keys.ARROW_DOWN)
.sendKeys(Keys.ENTER)
.build()
.perform();

// User Office 


WebElement UserOffice =
driver.findElement(By.xpath("//input[@id='react-select-6-input']"));
UserOffice.click();
Thread.sleep(2000);
UserOffice.sendKeys();
Thread.sleep(3000);
actions.sendKeys(Keys.ARROW_DOWN)
.sendKeys(Keys.ENTER)
.build()
.perform();



//Frequency


WebElement Frequency =
driver.findElement(By.xpath("//input[@id='react-select-8-input']"));
Frequency.click();
Thread.sleep(2000);
Frequency.sendKeys();
Thread.sleep(3000);
actions.sendKeys(Keys.ARROW_DOWN)
.sendKeys(Keys.ENTER)
.build()
.perform();


// ComplianceReviewer


WebElement ComplianceReviewer =
driver.findElement(By.xpath("//input[@id='react-select-9-input']"));
ComplianceReviewer.click();
Thread.sleep(2000);
ComplianceReviewer.sendKeys("Raj Bh");
Thread.sleep(3000);
actions.sendKeys(Keys.ARROW_DOWN)
.sendKeys(Keys.ENTER)
.build()
.perform();

// Task Name

WebElement TaskName = driver.findElement(By.xpath("//textarea[@id='textareaTask']"));
TaskName.sendKeys("CMP AT Task 001");

 
//TaskResponsibilty


WebElement TaskResponsibilty =
driver.findElement(By.xpath("//input[@id='react-select-11-input']"));
TaskResponsibilty.click();
Thread.sleep(2000);
TaskResponsibilty.sendKeys("Nikhilesh k");
Thread.sleep(3000);
actions.sendKeys(Keys.ARROW_DOWN)
.sendKeys(Keys.ENTER)
.build()
.perform();


//  TaskPriority



WebElement TaskPriority =
driver.findElement(By.xpath("//input[@id='react-select-13-input']"));
TaskPriority.click();
Thread.sleep(2000);
TaskPriority.sendKeys("High");
Thread.sleep(3000);
actions.sendKeys(Keys.ARROW_DOWN)
.sendKeys(Keys.ENTER)
.build()
.perform();


//taskDescription

//Task Name

WebElement taskDescription = driver.findElement(By.xpath("//textarea[@id='textareaTaskDescription']"));
taskDescription.sendKeys("CMP AT Task task Description");


//ExternalUserEmailID

WebElement ExternalUserEmailID = driver.findElement(By.xpath("//div[9]//div[2]//div[1]//div[1]//input[1]"));
ExternalUserEmailID.sendKeys("srokade@practiceleague.us");



driver.findElement(By.xpath("//div[@class='grid gridCol3']//div//div//div//input[@value='+']")).click();



//ComplianceAct


WebElement ComplianceAct =
driver.findElement(By.xpath("//input[@id='react-select-14-input']"));
ComplianceAct.click();
Thread.sleep(2000);
ComplianceAct.sendKeys("Act 13");
Thread.sleep(3000);
actions.sendKeys(Keys.ARROW_DOWN)
.sendKeys(Keys.ENTER)
.build()
.perform();


//ReleventAuthority


WebElement ReleventAuthority =
driver.findElement(By.xpath("//input[@id='react-select-15-input']"));
ReleventAuthority.click();
Thread.sleep(2000);
ReleventAuthority.sendKeys("Revenue Officer");
Thread.sleep(3000);
actions.sendKeys(Keys.ARROW_DOWN)
.sendKeys(Keys.ENTER)
.build()
.perform();


//Rule

WebElement Rule =
driver.findElement(By.xpath("//input[@id='react-select-16-input']"));
Rule.click();
Thread.sleep(2000);
Rule.sendKeys("Government of India");
Thread.sleep(3000);
actions.sendKeys(Keys.ARROW_DOWN)
.sendKeys(Keys.ENTER)
.build()
.perform();


//Applicability



WebElement Applicability = driver.findElement(By.xpath("//div[13]//div[1]//div[1]//input[1]"));
Applicability.sendKeys("Applicability");




//RuleReference


WebElement RuleReference = driver.findElement(By.xpath("//div[13]//div[2]//div[1]//input[1]"));
RuleReference.sendKeys("RuleReference");


//ComplianceRequirement



WebElement ComplianceRequirement = driver.findElement(By.xpath("//div[13]//div[3]//div[1]//input[1]"));
ComplianceRequirement.sendKeys("ComplianceRequirement");


//FormNottachments


WebElement FormNottachments = driver.findElement(By.xpath("//div[14]//div[1]//div[1]//input[1]"));
FormNottachments.sendKeys("FormNottachments");


//EffectsOfNonCompliance

WebElement EffectsOfNonCompliance = driver.findElement(By.xpath("/html[1]/body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[14]/div[2]/div[1]/input[1]"));
EffectsOfNonCompliance.sendKeys("EffectsOfNonCompliance");


//PenaltiesandImplications


WebElement PenaltiesandImplications = driver.findElement(By.xpath("//div[14]//div[3]//div[1]//input[1]"));
PenaltiesandImplications.sendKeys("PenaltiesandImplications");


//Remarks

WebElement Remarks = driver.findElement(By.xpath("//body/div[@id='root']/div/div[@class='mainContainer AfterLoginbody']/div[@class='listContainer formBox']/div[@class='containerFull customFormElements']/div[@class='containerWrapper']/div[15]/div[1]/div[1]/input[1]"));
Remarks.sendKeys("Remarks");


//complianceDescription

WebElement complianceDescription = driver.findElement(By.xpath("//div[15]//div[2]//div[1]//input[1]"));
complianceDescription.sendKeys("complianceDescription");

//Section 

WebElement Section = driver.findElement(By.xpath("//body/div[@id='root']/div/div[@class='mainContainer AfterLoginbody']/div[@class='listContainer formBox']/div[@class='containerFull customFormElements']/div[@class='containerWrapper']/div[16]/div[1]/div[1]/input[1]"));
Section.sendKeys("Section");

//Reminder

WebElement Reminder =
driver.findElement(By.xpath("//input[@id='react-select-17-input']"));
Reminder.click();
Thread.sleep(2000);
Reminder.sendKeys("2");
Thread.sleep(3000);
actions.sendKeys(Keys.ARROW_DOWN)
.sendKeys(Keys.ENTER)
.build()
.perform();


//ReminderforHOD


WebElement ReminderforHOD =
driver.findElement(By.xpath("//input[@id='react-select-18-input']"));
ReminderforHOD.click();
Thread.sleep(2000);
ReminderforHOD.sendKeys("2");
Thread.sleep(3000);
actions.sendKeys(Keys.ARROW_DOWN)
.sendKeys(Keys.ENTER)
.build()
.perform();




//createCompliance


WebElement createCompliance = driver.findElement(By.xpath("//input[@value='Save And Exit']"));

createCompliance.click();

Thread.sleep(5000);



WebElement createComplianceclick = driver.findElement(By.xpath("//input[@value='Ok']"));

createComplianceclick.click();




          }

    	   
       }



      

  





