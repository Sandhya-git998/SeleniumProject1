package Step_Definitions;


import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

import org.openqa.selenium.WebDriver;

import Base.DriverInstance;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;


public class StepDefinition_1 {
	static  WebDriver Driver;

    @Given("^User is on login page$")
    public void user_is_on_login_page() {
    	Driver = DriverInstance.getDriverInstance();
    }

    @When("^User enters username$")
    public void user_enters_username() {
        System.out.println("User enters username");
    }

    @And("^User enters myPassword$")
    public void user_enters_password() {
        System.out.println("User enters password");
    }

    @And("^User clicks on sign in button$")
    public void user_clicks_sign_in() {
        System.out.println("User clicks sign in");
    }

    @When("^User clicks on logout button$")
    public void user_clicks_logout() {
        System.out.println("User clicks logout");
    }

    @Then("^User should be logged out$")
    public void user_should_be_logged_out() {
        System.out.println("User logged out");
    }

    // Registration scenario
    @Given("^User is on registration page$")
    public void user_is_on_registration_page() {
        System.out.println("User is on registration page");
    }

    @And("^User enters email$")
    public void user_enters_email() {
        System.out.println("User enters email");
    }

    @And("^User enters password$")
    public void user_enters_password_registration() {
        System.out.println("User enters password");
    }

    @And("^User enters confirm password$")
    public void user_enters_confirm_password() {
        System.out.println("User enters confirm password");
    }

    @And("^User enters DOB$")
    public void user_enters_dob() {
        System.out.println("User enters DOB");
    }

    @And("^User enters phone number$")
    public void user_enters_phone_number() {
        System.out.println("User enters phone number");
    }

    @And("^User enters address$")
    public void user_enters_address() {
        System.out.println("User enters address");
    }

    @And("^User click on Home address type$")
    public void user_clicks_home_address_type() {
        System.out.println("User clicks home address type");
    }

    @And("^User enters country$")
    public void user_enters_country() {
        System.out.println("User enters country");
    }

    @And("^User enters state$")
    public void user_enters_state() {
        System.out.println("User enters state");
    }

    @And("^User enters city$")
    public void user_enters_city() {
        System.out.println("User enters city");
    }

    @And("^User enters zipcode$")
    public void user_enters_zipcode() {
        System.out.println("User enters zipcode");
    }

    @And("^User click on agree check box$")
    public void user_clicks_agree_checkbox() {
        System.out.println("User clicks agree checkbox");
    }

    @And("^User click on signup button$")
    public void user_clicks_signup_button() {
        System.out.println("User clicks signup button");
    }

    @Then("^User account should be created$")
    public void user_account_created() {
        System.out.println("User account created");
    }
}

