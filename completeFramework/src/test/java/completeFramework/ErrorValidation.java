package completeFramework;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.ui.pages.CartPage;
import com.ui.pages.CheckoutPage;
import com.ui.pages.LandingPage;
import com.ui.pages.ProductCatalogue;

public class ErrorValidation extends BaseTest{

	@Test(groups="error")
	public void LoginErrorValidation() throws IOException {
		landingPage.login("testersit32@gmail.com","Royydy@789"); 
		String errorMessage=landingPage.invalidLogin();
		Assert.assertEquals(errorMessage, "Incorrect email or password.");
	}
	@Test
	public void ProductErrorValidation() throws IOException {
			String ProductName = "ZARA COAT 3";

			ProductCatalogue productCatalogue=landingPage.login("testersit32@gmail.com","Rowdy@789");       			
	        List<WebElement> products=productCatalogue.getProductsList();
	        productCatalogue.addProductToCart(ProductName);
	        CartPage cartPage=productCatalogue.navigateToCartPage();
	        
	        Boolean match = cartPage.verifyCartProducts("Zara Caot");
	        Assert.assertFalse(match);
	        
		}
        
//		for(int i=0;i<products.size();i++) {
//			String name=products.get(i).findElement(By.cssSelector("b")).getText();
//			if(name.equals(ProductName)) {
//				products.get(i).findElement(By.cssSelector(".card-body button:last-of-type")).click();
//			}
//		}
 
		
		
	}

