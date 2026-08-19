package com.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ui.utility.browserUtility;

public class CheckoutPage extends browserUtility{

    WebDriver driver;
    String countryName="india";
	
	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css=".form-group input")
	WebElement countryField;
	
	@FindBy(css=".ta-item:nth-of-type(2)")
	WebElement selectedCountry;
	
	@FindBy(css=".action__submit")
	WebElement submit;
	
	@FindBy(css=".hero-primary")
	WebElement thankyouMsg;	
	
	By visibleCountryName=By.cssSelector(".ta-results");
	
	public void paymentDetails() {
		keywordSendKeys(countryField,countryName);
		waitForElementToAppear(visibleCountryName);
		selectedCountry.click();
	}
	
	public String thankYou() {
		submit.click();
		String confirmMessage=thankyouMsg.getText();
		return confirmMessage;
	}
	
	
}
