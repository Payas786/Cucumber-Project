package org.helping;

import java.awt.AWTException;
import java.awt.Robot;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import javax.swing.plaf.basic.BasicInternalFrameTitlePane.MaximizeAction;

import org.apache.commons.io.FileUtils;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class BaseClass {
	
	public static WebDriver driver;
	public static Actions a;
	public static Robot r;
	
	
	
	public static void openFireFox() {
		driver = new FirefoxDriver();
	}
	
	public static void getThetitle() {
    String title = driver.getTitle();
	System.out.println(title);
	 }

    public static void getTheCurrentURL() {
	String url = driver.getCurrentUrl();
    System.out.println(url);
	 }
    
    public static void clickTheButton(WebElement element) {
    element.click();
	 }
    
    public static void passThevalue(WebElement element,String value) {
    element.sendKeys(value);	
	 }
    
    public static void closeTheBrowser() {
    driver.quit();
	 }
    
    public static void lanuchURL(String value) {
    driver.get(value);		

	}
    
    
    public static String getTheTextValue(WebElement element) {
    String text = element.getText();
    System.out.println(text);
    return text;
    
	}
  
    public static void getTheAttribute(WebElement element, String value) {
    element.getAttribute(value);
    }
    
    public static void MaximizeTheWindow() {
    driver.manage().window().maximize();
	}
    
    public static void moveToTheElement(WebElement element) {
    a = new Actions(driver);
    a.moveToElement(element).perform();
	}
    
    public static void dragAndDrop(WebElement sorces , WebElement destination) {
    a = new Actions(driver);
    a.dragAndDrop(sorces , destination ).perform();
	}
    
    public static void keyPressAction(String value) {
    a= new Actions(driver);
    a.keyDown(value).perform();
	}
    
    public static void KeyreleseAction(String value) {
	a= new Actions(driver);	
	a.keyUp(value).perform();
	}
    
    public static void doubleClick() {
    a= new Actions(driver);
    a.doubleClick().perform();
    }
    
    public static  void KeyPressRobot(int  text) throws AWTException {
    r = new Robot();
    r.keyPress(text);
    
	}
    
    public static void KeyReleseRobot(int value) throws AWTException {
    r = new Robot();
    r.keyRelease(value);
	}
    
    public static void acceptAlret() {
    Alert a = driver.switchTo().alert();
    a.accept();
	}
    
    public static void dismissAlret() {
    Alert a = driver.switchTo().alert();
    a.dismiss();
	}
    
    public static void TakeTheScreenShot(String path) throws IOException {
	
    TakesScreenshot tk = (TakesScreenshot)driver;
    File scr = tk.getScreenshotAs(OutputType.FILE);
    File des = new File(path);
    des.createNewFile();
    FileUtils.copyFile(scr, des);
    
	}
    
    public static void handleTheWindow() {
    	String parentId = driver.getWindowHandle();
    	System.out.println(parentId);
    	
	}  
    public static void handleTheWindows(int index) {
    	
		Set<String> childId = driver.getWindowHandles();
		System.out.println(childId);
		List<String> l = new LinkedList();
		l.addAll(childId);
		String  value= l.get(index);
		driver.switchTo().window(value);
	}
    
    
    public static void impliciteWait(int second) {
	driver.manage().timeouts().implicitlyWait(Duration.ofMillis(second));
    	
	}
    
    public static void switchTheFrame(WebElement Ref) {
    	driver.switchTo().frame(Ref);
    
	}
    
    public static void waits(int code) throws InterruptedException {
		Thread.sleep(code);

	}
    
    
   
    
   
    

    
	}
    
    
	

