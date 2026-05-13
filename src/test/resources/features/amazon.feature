Feature: Aamazon Product Search
Scenario: Search Products
Given user launches Amazon website
When user searches for <"products">
Then search results should be displayed


 
Scenario: Invalid login validation 
Given user opens amazon login page
When user enters invalid username and password
And Clicks on sigin in
Then error message should be displayed


