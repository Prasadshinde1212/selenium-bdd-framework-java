Feature: Search Product Feature

Scenario: Search Product Feature
     Given User Launch browser
     Then Verify that home page is visible successfully
     Then Click on Products button
     And Verify user is navigated to ALL PRODUCTS page successfully
     Then Enter product name in search input and click search button
	 And Verify SEARCHED PRODUCTS is visible
	 Then Verify all the products related to search are visible