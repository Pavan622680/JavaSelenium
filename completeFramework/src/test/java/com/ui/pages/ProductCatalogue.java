package com.ui.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ui.utility.browserUtility;

public class ProductCatalogue extends browserUtility{
	WebDriver driver;
	
	public ProductCatalogue(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css=".mb-3")
	List<WebElement> products;
	
	@FindBy(css=".ng-animating")
	WebElement disappear;
	
	By productBy=By.cssSelector(".mb-3");
	By productText = By.cssSelector("b");
	By addToCart=By.cssSelector(".card-body button:last-of-type");
	By toaster=By.cssSelector("#toast-container");
	
    
	public List<WebElement> getProductsList() {
		waitForElementToAppear(productBy);
		return products;
	}

	public void addProductToCart(String actualProductName) {
		for(int i=0;i<products.size();i++) {
			String name=products.get(i).findElement(productText).getText();
			if(name.equals(actualProductName)) {
				products.get(i).findElement(addToCart).click();
			}
		}
		waitForElementToAppear(toaster);
		waitForElementToDisappear(disappear);
	}
	
	
	
}
