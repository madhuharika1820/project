Feature: To validate the flipkart application

Background:
Given launch the flipkart application
When close the popup
Then it should navigate to the home page

Scenario:to validate the search functionally
Given user enter the text in the search field
When click the search button 
Then it should navigate to the search result page and display the relevent details