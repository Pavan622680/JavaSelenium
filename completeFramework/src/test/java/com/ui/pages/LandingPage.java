package com.ui.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ui.utility.browserUtility;

public class LandingPage extends browserUtility{
	WebDriver driver;
	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="userEmail")
	WebElement userEmail;
    
	@FindBy(id="userPassword")
	WebElement password;
	
	@FindBy(id="login")
	WebElement submit;
	
	@FindBy(css="[class*='flyInOut']")
	WebElement errorMessage;
	
	
	public ProductCatalogue login(String email,String pwd) {
		userEmail.sendKeys(email);
		password.sendKeys(pwd);
		submit.click();
		ProductCatalogue productCatalogue=new ProductCatalogue(driver);	
		return productCatalogue;
	}
	
	public void goTo(String url) {
		driver.get(url);
	}
	
	public String invalidLogin() {
		waitForElementToAppear(errorMessage);
		String errorText=errorMessage.getText();
		return errorText;
	}
	
}
