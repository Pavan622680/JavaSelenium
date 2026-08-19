package com.ui.utility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.Browser;


public class BrowserUtility{
    WebDriver driver;
	
	public WebDriver getDriver() {
	return driver;
}

	public BrowserUtility(WebDriver driver) {
		super();
		this.driver=driver;
	}
	
	public BrowserUtility(String browserName) {
		if(browserName.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
		}
		else if(browserName.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
		}
		else {
			driver=new FirefoxDriver();
		}
	}
	
	public BrowserUtility(Browser browserName) {
		if(browserName==Browser.CHROME) {
			driver=new ChromeDriver();
		}
		else if(browserName==Browser.EDGE) {
			driver=new EdgeDriver();
		}
		else {
			driver=new FirefoxDriver();
		}
	}
	 
	public void goToWebsite(String url) {
		driver.get(url);
		driver.manage().window().maximize();
	}

	public void clickOn(By locator) {
		WebElement element=driver.findElement(locator);
		element.click();
	}

	public void sendKeys(By locator, String value) {
		WebElement element=driver.findElement(locator);
		element.sendKeys(value);
		
	}
	
	public String getText(By locator) {
		WebElement element=driver.findElement(locator);
		return element.getText();
	}

	

}
