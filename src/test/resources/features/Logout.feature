Feature: Logout functionality 

Background:
    Given user on login page
    When user enters username and password
    Then user should navigate to dashboard

Scenario: Logout after login and validation

	And  click on Profile section
	When dropdown should be opened
	Then click on logout
