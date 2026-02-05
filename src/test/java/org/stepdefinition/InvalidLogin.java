package org.stepdefinition;

import java.time.Duration;

import org.POM.InvalidPojo;
import org.helping.BaseClass;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class InvalidLogin extends BaseClass {
	InvalidPojo i;

@Given("the user is on the SauceDemo login page")
public void the_user_is_on_the_SauceDemo_login_page() {
	
	openFireFox();
	lanuchURL("https://www.saucedemo.com/");
	MaximizeTheWindow();
}

@When("the user enters an invalid username and password")
public void the_user_enters_an_invalid_username_and_password() {
	
	 i = new InvalidPojo();

	WebElement invalidUser = i.getInvalidUser();
	WebElement invalidpass = i.getInvalidpass();
	WebElement clickLogin = i.getClickLogin();
	
	passThevalue(invalidUser,"WrongUser");
	passThevalue(invalidpass, "Wrongpass");
	clickTheButton(clickLogin);
	
}

@Then("an error message should be displayed")
public void an_error_message_should_be_displayed() {
	i = new InvalidPojo();
	WebElement errormsg = i.getErrormsg();
	
	Assert.assertTrue( errormsg.isDisplayed());
	
	System.out.println("Error Message is Shown");
	
	
	
	
  
}

}
