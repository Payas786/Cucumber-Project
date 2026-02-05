package org.stepdefinition;


import java.time.Duration;

import org.POM.ValidLoginpojo;
import org.helping.BaseClass;


import org.jspecify.annotations.Nullable;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v134.page.model.LaunchHandler;

import io.cucumber.datatable.dependency.com.fasterxml.jackson.databind.deser.Deserializers.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ValidLoginPage extends BaseClass {
	ValidLoginpojo v ;
	
	@Given("the user is on the SauceDemo Login Page")
	public void the_user_is_on_the_SauceDemo_Login_Page() {
	openFireFox();
	lanuchURL("https://www.saucedemo.com/");
	MaximizeTheWindow();
	
  
	}

	@When("the user enters valid username and password")
	public void the_user_enters_valid_username_and_password() {
		
		    v = new ValidLoginpojo();
		  
			WebElement userName = v.getUserName();
			WebElement password = v.getPassword();
			passThevalue(userName,"standard_user");
			passThevalue(password, "secret_sauce");
			
        
	}

	@When("clicks on the login button")
	public void clicks_on_the_login_button() {
		v= new ValidLoginpojo();
		WebElement login = v.getLogin();
		clickTheButton(login);
	}

	@Then("the products page should be displayed")
	public void the_products_page_should_be_displayed() throws InterruptedException {
		
		waits(3000);
		String currentUrl = driver.getCurrentUrl();
		Assert.assertTrue(currentUrl.contains("inventory"));
		System.out.println("product page is displayed");
		
	}
	
}

	