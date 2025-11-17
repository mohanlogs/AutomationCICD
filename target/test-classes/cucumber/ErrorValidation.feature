@tag
Feature:
Error validation

@Regression
@tag2
Scenario Outline: Title

Given I landed on Ecommerce Page
When Logged in with username <username> and <password>
Then "Incorrect email or password." message is displayed

Examples:
	|username  |password |
	|monsuns@gmail.com|Pass@1234|


