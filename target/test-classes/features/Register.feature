Feature: Register functionality

Scenario: User creates an account only with mandatory fields
Given User navigates to register account page
When User enters the details into below fields
| firstName | Test               |
| lastName  | User               |
| telephone | 5555555555         |
| password  | 1@23456            |
And User selects privacy policy
And User clicks on continue button
Then User account should get created successfully

Scenario: User creates an account only with all fields
Given User navigates to register account page
When User enters the details into below fields
| firstName | Test               |
| lastName  | User               |
| telephone | 5555555555         |
| password  | 1@23456            |
And User selects Yes for Newsletter
And User selects privacy policy
And User clicks on continue button
Then User account should get created successfully

Scenario: User creates a duplicate account
Given User navigates to register account page
When User enters the details into below fields with duplicate email
| firstName | Test               |
| lastName  | User               |
| email     | abcdef06@gmail.com|
| telephone | 5555555555         |
| password  | 1@23456            |
And User selects Yes for Newsletter
And User selects privacy policy
And User clicks on continue button
Then User should get a proper warning about duplicate email

Scenario: User creates an acoount without filling any details 
Given User navigates to register account page
When User dont enter any details into fields
And User clicks on continue button
Then User should get proper warning messages for every mandatory field
