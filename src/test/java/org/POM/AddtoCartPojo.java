package org.POM;

import org.helping.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddtoCartPojo extends BaseClass {
	
	public AddtoCartPojo() {
 
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//*[@id='add-to-cart-sauce-labs-backpack']")
	private WebElement Add1;
	
	@FindBy(xpath = "//*[@id='add-to-cart-sauce-labs-bike-light']")
	private WebElement Add2;
	
	@FindBy(xpath = "//a[@class='shopping_cart_link']")
	private WebElement Clickbadge;

	public WebElement getAdd1() {
		return Add1;
	}

	public WebElement getAdd2() {
		return Add2;
	}

	public WebElement getClickbadge() {
		return Clickbadge;
	}
	
	
	
	
	
	
	
	
	
	

}
