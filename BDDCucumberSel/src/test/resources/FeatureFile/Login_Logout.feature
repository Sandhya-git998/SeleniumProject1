Feature: Registered and non-registered user will open application and perform activities

	Scenario: Registered user comes to application login and logout
		Given User is on login page
		When User enters username
		And User enters myPassword
		And User clicks on sign in button
		When User clicks on logout button
		Then User should be logged out
	
	Scenario:  Non Registered user comes to the application comes to Application register and login.
		Given User is on registration page
		When User enters username
		And User enters email
		And User enters password
		And User enters confirm password
		And User enters DOB
		And User enters phone number
		And User enters address
		And User click on Home address type
		And User enters country
		And User enters state
		And User enters city
		And User enters zipcode
		And User click on agree check box
		And User click on signup button
		Then User account should be created
		
