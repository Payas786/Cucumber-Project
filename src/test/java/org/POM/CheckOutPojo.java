package org.POM;

import org.helping.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOutPojo extends BaseClass {
	
	public CheckOutPojo() {

		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//button[@id='checkout']")
	private WebElement clickCheckout;
	
	@FindBy(id = "first-name")
	private WebElement FirstName;
	
	@FindBy(id = "last-name")
	private WebElement LastName;
	
	@FindBy(id = "postal-code")
	private WebElement postalCode;
	
	@FindBy(id = "continue")
	private WebElement ClickContinue;
	
	@FindBy(id = "finish")
	private WebElement finish;

	public WebElement getClickCheckout() {
		return clickCheckout;
	}

	public WebElement getFirstName() {
		return FirstName;
	}

	public WebElement getLastName() {
		return LastName;
	}

	public WebElement getPostalCode() {
		return postalCode;
	}

	public WebElement getClickContinue() {
		return ClickContinue;
	}

	public WebElement getFinish() {
		return finish;
	}
	
}
