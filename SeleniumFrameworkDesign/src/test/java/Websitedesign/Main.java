package Websitedesign;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Main extends Basetest {

	    @Test
	    public void testing() throws InterruptedException, IOException {
		String itemswanted = "IPHONE 13 PRO";
		loginPage login=launchApplication();
		ProductsList products=login.login("testersit32@gmail.com", "Rowdy@789");
		products.SelectionOfProducts(itemswanted);
		CartPage cartpage=products.CartSelection();
		cartpage.VerifyCartItems(itemswanted);
		PaymentPage paymentpage=cartpage.NavigateToCheckOutPage();
		paymentpage.Paymentdetails("india");
		String expectedmsg=paymentpage.successmessage();
		Assert.assertEquals(expectedmsg, "THANKYOU FOR THE ORDER.");
		
		
			
		
		
		
//		List<WebElement> productslist=driver.findElements(By.cssSelector(".card-body h5 b"));
//		List wanteditems=Arrays.asList(itemswanted);
//        for(int i=0;i<productslist.size();i++)
//        {
//        	String product=productslist.get(i).getText();
//        	if(wanteditems.contains(product))
//        	{
//        		driver.findElements(By.xpath("//button[text()=' Add To Cart']")).get(i).click();
//        		Thread.sleep(1000);
//        	}
//        }
//        driver.findElement(By.xpath("//button[contains(text(),'Cart')]/parent::li")).click();
//        List<WebElement> cartlist=driver.findElements(By.cssSelector(".cartSection h3"));
//        for(int i=0;i<cartlist.size();i++)
//        {
//        	String cartitems=cartlist.get(i).getText();
//        	Assert.assertTrue(wanteditems.contains(cartitems));
//        }
//        Thread.sleep(2000);
//        driver.findElement(By.cssSelector("body")).sendKeys(Keys.CONTROL, Keys.END); 
//        driver.findElement(By.cssSelector(".totalRow button")).click();
//        driver.findElement(By.cssSelector(".form-group input")).sendKeys("india");
//        List<WebElement> countries=driver.findElements(By.xpath("//button[contains(@class,'ta-item')]/span"));
//        for(int i=0;i<countries.size();i++)
//        {
//        	String country=countries.get(i).getText();
//        	if(country.equals("India")) {
//        		countries.get(i).click();
//        	}
//        }
//        driver.findElement(By.xpath("//a[contains(@class,'action__submit')]")).click();
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[@class='hero-primary']")));
//        String successmsg=driver.findElement(By.xpath("//h1[@class='hero-primary']")).getText();
//        Assert.assertEquals(successmsg, "THANKYOU FOR THE ORDER.");
//        
	}

}
