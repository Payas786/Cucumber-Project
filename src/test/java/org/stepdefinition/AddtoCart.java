package org.stepdefinition;


import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.POM.AddtoCartPojo;
import org.POM.CheckOutPojo;
import org.POM.ValidLoginpojo;
import org.helping.BaseClass;
import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AddtoCart extends BaseClass {
	
	ValidLoginpojo v; 
	AddtoCartPojo a ;
	CheckOutPojo c;
	
	@Given("the user is logged into the SauceDemo application with valid credentials")
	public void the_user_is_logged_into_the_SauceDemo_application_with_valid_credentials() throws InterruptedException  {
		
		openFireFox();
		lanuchURL("https://www.saucedemo.com/");
		MaximizeTheWindow();
		
		   v = new ValidLoginpojo();
		   
	  WebElement userName = v.getUserName();
	  WebElement password = v.getPassword();
	  WebElement login = v.getLogin();
			
	  passThevalue(userName,"standard_user");
	  passThevalue(password, "secret_sauce");
	  clickTheButton(login);
	  waits(3000);
	  
       
	}

	@When("the user adds any two products to the cart")
	public void the_user_adds_any_two_products_to_the_cart() {
		
	        a = new AddtoCartPojo();
	       WebElement add1 = a.getAdd1();
	       WebElement add2 = a.getAdd2();
	    
	          clickTheButton(add1);
	          clickTheButton(add2);
	          
	}

	@Then("the cart badge should display {int} items")
	public void the_cart_badge_should_display_items(Integer int1) {
		
		WebElement clickbadge = a.getClickbadge();
		clickTheButton(clickbadge);
		
	}

	@When("proceeds to checkout")
	public void proceeds_to_checkout() {
		
         c = new CheckOutPojo();
    
        WebElement checkout = c.getClickCheckout();
        clickTheButton(checkout);
    
	}

	@When("the user enters valid checkout information")
	public void the_user_enters_valid_checkout_information() {
		
	 c = new CheckOutPojo();
		
		WebElement firstName = c.getFirstName();
		WebElement lastName = c.getLastName();
		WebElement postalCode = c.getPostalCode();
		WebElement clickContinue = c.getClickContinue();
		
		
		passThevalue(firstName,"Mohammed");
		passThevalue(lastName,"Payas");
		passThevalue(postalCode, "789493");
		
		clickTheButton(clickContinue);
		
		
	}

	@When("finishes the purchase")
	public void finishes_the_purchase() {
		 c = new CheckOutPojo();
		 WebElement finish = c.getFinish();
		 clickTheButton(finish);
	   
	   
	}
	

	@Then("a confirmation message should be displayed")
	
	public void a_confirmation_message_should_be_displayed() throws IOException {
		
		WebElement verify = driver.findElement(By.xpath("//h2[text()='Thank you for your order!']"));
		
		Assert.assertTrue(verify.isDisplayed());
		
		System.out.println("Thank you for your order message is shown");
		
	}
}

	

