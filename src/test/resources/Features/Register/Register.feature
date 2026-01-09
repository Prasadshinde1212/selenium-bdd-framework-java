Feature: Register feature

Scenario: User Sign-up Scenario
	Given User on Application Home Page   
	Then Application Page Title is verify
	And User clicks on Signup / Login & verify Title 
	Then user enters Name & emails for sign up 
	And user clicks on Signup Button & verify title 
	Then user enter account information 
	And clicks on  Create account button
	When User navigate to Signup Profile Page 
	
	
	