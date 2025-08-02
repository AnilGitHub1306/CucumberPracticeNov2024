Feature: Product

@Sanity @Regression
Scenario: Verify that the number of product present on the home page
	Given User launch the chrome browser
	When user navigate to the url "https://www.saucedemo.com/v1/"
	And User enter the valid username "standard_user"
	And User enter the valid password "secret_sauce"
	And User click on login button
	Then Page title should be "Swag Labs"
	And Number of product on the home page is 6
	And User click on menu button
	And User click on logout button
	Then Page title should be "Swag Labs" 
	And User close the browser
