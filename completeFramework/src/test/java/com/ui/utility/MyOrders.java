package com.ui.utility;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MyOrders extends browserUtility{

	WebDriver driver;

	public MyOrders(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css="tbody tr td:nth-of-type(2)")
	List<WebElement> orderedProducts;
	
	public Boolean verifyOrdersProducts(String actualProductName){
		Boolean match = orderedProducts.stream().anyMatch(orderedProduct->orderedProduct.getText().equalsIgnoreCase(actualProductName));
		return match;
	}
	
}
