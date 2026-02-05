package org.POM;

import org.helping.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ValidLoginpojo extends BaseClass {
	

	public ValidLoginpojo() {

			PageFactory.initElements(driver,this);
		
	}
		
	@FindBy(xpath = "//input[@placeholder='Username']")
	private WebElement UserName;
	
	@FindBy(xpath = "//input[@placeholder='Password']")
	private  WebElement Password;
	
	@FindBy(id="login-button")
	private  WebElement login;

	public WebElement getUserName() {
		return UserName;
	}

	public  WebElement getPassword() {
		return Password;
	}

	public WebElement getLogin() {
		return login;
	}
	
	
	
	

}
