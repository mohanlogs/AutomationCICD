@tag
Feature:
Purchase the order from Ecommerce website 
I want to use this template for feature file

Background:
Given I landed on Ecommerce Page

@Regression
@tag
Scenario Outline:
Positive test for submitting the order
Given Logged in with username <username> and <password>
When I added product <productName> to cart
And Checkout <productName> and submit the order
Then "THANKYOU FOR THE ORDER." message is displayed on confirmation page

Examples:
	|username  |password |productName|
	|monsun@gmail.com|Pass@1234|ZARA COAT 3|


