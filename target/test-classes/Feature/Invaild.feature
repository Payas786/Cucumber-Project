Feature: Login functionality for SauceDemo

As a user 
I want to try Logging in with invalid credentials 
So that I can see an error message 

Scenario: Invalid Login 
Given the user is on the SauceDemo login page
When the user enters an invalid username and password 
And clicks on the login button 
Then an error message should be displayed