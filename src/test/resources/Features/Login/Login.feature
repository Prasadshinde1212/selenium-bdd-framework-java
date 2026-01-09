Feature: Login feature

Scenario Outline: User Login Scenario
	Given User is on Application Home Page
	Then Application Page Title is
	Then User enters "<username>" and "<password>"
	And user clicks on Login Button
	When User navigate to user Profile Page 
	Then Close the browser
	
Examples:
		| username | password |
		| Prasadshinde112 | Prasad@1212 |
		| Pawangajmal199 | Pawan@1998 |
		| Rohitborde1515 | Rohit@1515 |
	 	| Poojakale1705 | Pooja@1705 | 