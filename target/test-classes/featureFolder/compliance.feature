Feature: Login Test


@smoke
  Scenario: Login with valid credentials
   
    Given User opens browser and enters URL
    When User enters username and password
    And User clicks login button
    Then User should see dashboard
    
    @smoke 
    Scenario: Create Should create Compliance
 
    Then User should see Create Compliance page
    Then Create Compliance enter company name 
    
    |Companyename|Compliancetype|Statutorycategory|Compliancename|Complianceseverity|Useroffice|Frequency|Compliancereviewer|Taskname|Taskresponsibilty|Taskpriority|Taskdescription|ExternalUser|Complianceact|

    |Gravity|Local|EHS laws|Test CMP 001|Criminal|Pune|Once|Raj Bh|Test CMP 001 Task|Nikhilesh Kh|High|Test Task|srokade@praticeleague.us|Act 13|
    

