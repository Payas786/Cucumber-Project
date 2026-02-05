Feature: Login funtionality for sauceDemo
As a registered user 
I want to log into the SauceDemo application 
So that I can view the products page
Scenario: Valid Login 
Given the user is on the SauceDemo Login Page
When the user enters valid username and password
And clicks on the login button 
Then the products page should be displayed


