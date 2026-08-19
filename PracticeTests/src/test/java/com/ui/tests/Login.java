package com.ui.tests;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.ui.utility.BrowserUtility;
import com.ui.utility.PropertiesUtility;

import junit.framework.Assert;

public class Login{
	

	public WebDriver driver;
	@BeforeTest
	   public void setUp() {
		driver=new ChromeDriver();
	}

	@Test
	   public void applicationFunctionality() throws IOException {
		 BrowserUtility b=new BrowserUtility(driver);
		 b.maximize();
		 b.goToWebsite(PropertiesUtility.readProperty("URL"));
		
		
		
		
//		WebDriver driver=new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.get("https://www.saucedemo.com/");
//		driver.manage().window().maximize();
//		String productNameToAdd = "Sauce Labs Bolt T-Shirt";
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//		driver.findElement(By.id("user-name")).sendKeys("standard_user");
//		driver.findElement(By.id("password")).sendKeys("secret_sauce");
//		driver.findElement(By.id("login-button")).click();
//		List<WebElement> productele = driver.findElements(By.xpath("//a[@href=\"#\"]/div"));
//		List<WebElement> addToCart = driver.findElements(By.xpath("//button[text()='Add to cart']"));
//		for(int i=1;i<productele.size();i++) {
//			String productName = productele.get(i).getText();
//			if(productName.equalsIgnoreCase(productNameToAdd)){
//				addToCart.get(i).click();
//			}
//			
//		}
//		driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
//		String cartProductName = driver.findElement(By.xpath("//div[@class='cart_item_label']/a/div")).getText();
//		Assert.assertEquals(productNameToAdd, cartProductName);
//		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
//		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("//button[@id='checkout']"))));
//		driver.findElement(By.xpath("//button[@id='checkout']")).click();
//		driver.findElement(By.id("first-name")).sendKeys("pavan");
//		driver.findElement(By.id("last-name")).sendKeys("random");
//		driver.findElement(By.id("postal-code")).sendKeys("567884");
//		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.name("continue"))));
//		driver.findElement(By.name("continue")).click();

	}

}
