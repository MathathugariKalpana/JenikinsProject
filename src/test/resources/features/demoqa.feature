Feature: Demoqa Login
Scenario: Validate  login functionality
Given User is on the demoqa login page
When User enters username and password 
And Clicks on login button
Then User is on homepage
