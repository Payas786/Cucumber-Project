package org.POM;

import org.helping.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class InvalidPojo extends BaseClass {
	
	public InvalidPojo() {

		PageFactory.initElements(driver, this);
	
	}
	
	@FindBy(xpath = "//input[@placeholder='Username']")
	private WebElement InvalidUser;
	
	@FindBy(xpath = "//input[@placeholder='Password']")
	private WebElement Invalidpass;
	
	@FindBy(xpath = "//input[@type='submit']")
	private WebElement ClickLogin;
	
	@FindBy(xpath="//div[@class='error-message-container error']")
	private WebElement Errormsg;
	
	public WebElement getClickLogin() {
		return ClickLogin;
	}
	public WebElement getInvalidUser() {
		return InvalidUser;
	}

	public WebElement getInvalidpass() {
		return Invalidpass;
	}

	public WebElement getErrormsg() {
		return Errormsg;
	}
	
	
	


}
