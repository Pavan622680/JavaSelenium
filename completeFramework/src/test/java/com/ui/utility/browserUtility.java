package com.ui.utility;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.ui.pages.CartPage;

import completeFramework.BaseTest;

public class browserUtility {
    
	WebDriver driver;
	
	public browserUtility(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css="[routerlink*='cart']")
	WebElement cartHeader;

	@FindBy(css="[routerlink*='myorders']")
	WebElement myOrders;
	
	public void waitForElementToAppear(By locator) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	public void waitForElementToAppear(WebElement locator) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(1));
		wait.until(ExpectedConditions.visibilityOf(locator));
	}
	
	public void waitForElementToDisappear(WebElement locator) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.invisibilityOf(locator));
	}
	
	public CartPage navigateToCartPage() {
		cartHeader.click();
		CartPage cartPage=new CartPage(driver);
		return cartPage;
	}
	
	public MyOrders navigateToMyOrdersPage() {
		myOrders.click();
		MyOrders myOrders=new MyOrders(driver);
		return myOrders;
	}
	 
	public void keywordSendKeys(WebElement ele,String countryName) {
		Actions a=new Actions(driver);
		a.sendKeys(ele, countryName).build().perform();
	}
	
}
