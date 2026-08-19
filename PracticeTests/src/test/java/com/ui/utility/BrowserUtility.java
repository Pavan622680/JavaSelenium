package com.ui.utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.ui.tests.BaseTest;

public class BrowserUtility{
	
	public WebDriver driver;
	
	public BrowserUtility(WebDriver driver) {
	  	this.driver=driver;
	}
	
	public void maximize() {
		driver.manage().window().maximize();
	}
	
	public void goToWebsite(String url) {
		driver.get(url);
	}

}