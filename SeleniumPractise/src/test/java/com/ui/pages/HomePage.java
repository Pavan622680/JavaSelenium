package com.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.Browser;

import com.ui.utility.BrowserUtility;

public class HomePage extends BrowserUtility{
    
    By SIGN_IN_ELEMENT=By.xpath("//a[contains(text(),'Sign')]");
	public HomePage(Browser browserName) {
		super(browserName);
		goToWebsite("https://www.automationpractice.pl/index.php?");
	}
	public LoginPage goToLoginPage() {
		clickOn(SIGN_IN_ELEMENT);
		LoginPage loginPage=new LoginPage(getDriver());
		return loginPage;
	
	}

	

}
