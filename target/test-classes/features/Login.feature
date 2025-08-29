Feature: Login functionality 
	
Scenario Outline: Login with valid credentials
Given user navigates to login page
When user enters valid email address <username> into email field
And user enters valid password <password> into password field 
And user clicks on login button
Then user should get successfully logged in
Examples:
|username|password|
|abcdef06@gmail.com|1@2345|
|xyz1106@gmail.com|9876@K|

Scenario: Login with invalid credentials
Given user navigates to login page
When user enters invalid email address into email field
And user enters invalid password "1@234567" into password field 
And user clicks on login button
Then user should get a warning message about credentials mismatch

Scenario: Login with valid email and invalid password
Given user navigates to login page
When user enters valid email address "abcdef06@gmail.com" into email field
And user enters invalid password "1@234567" into password field 
And user clicks on login button
Then user should get a warning message about credentials mismatch

Scenario: Login with invalid email and valid password
Given user navigates to login page
When user enters invalid email address into email field
And user enters valid password "1@2345" into password field 
And user clicks on login button
Then user should get a warning message about credentials mismatch

Scenario: Login with empty credentials
Given user navigates to login page
When user dont enter any email address into email field
And user dont enter password into password field 
And user clicks on login button
Then user should get a warning message about credentials mismatch
