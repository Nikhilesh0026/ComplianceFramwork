Feature: Sending email campaigns
Background:
Given user should be at campaign page

@sanity
Scenario: create campaign
When user clicks on create campaign button
And user enters the information
Then campaign should get created

@smoke
Scenario: update campaign
When user schedule the campaign by updating
Then campaign should get schedule

@functional
Scenario: delete campaign
When user click on delete button
Then campaign should get deleted

