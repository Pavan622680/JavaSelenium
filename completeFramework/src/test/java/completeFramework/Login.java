package completeFramework;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.ui.pages.CartPage;
import com.ui.pages.CheckoutPage;
import com.ui.pages.LandingPage;
import com.ui.pages.ProductCatalogue;
import com.ui.utility.MyOrders;

public class Login extends BaseTest{

	String ProductName = "ZARA COAT 3";
	@Test(dataProvider="testData",groups="Purchase")
	public void submitOrder(HashMap<String,String> input) throws IOException {

		ProductCatalogue productCatalogue=landingPage.login(input.get("email"),input.get("password"));       			
        List<WebElement> products=productCatalogue.getProductsList();
        productCatalogue.addProductToCart(ProductName);
        CartPage cartPage=productCatalogue.navigateToCartPage();
        
        Boolean match = cartPage.verifyCartProducts(ProductName);
        Assert.assertTrue(match);
        
        CheckoutPage checkoutPage=cartPage.goToCheckout();
        checkoutPage.paymentDetails();
        String expectedThankYouMessage=checkoutPage.thankYou();
        Assert.assertEquals("THANKYOU FOR THE ORDER.", expectedThankYouMessage);
      		
	}
	
	@Test(dependsOnMethods="submitOrder")
	public void OrderHistory() {
		ProductCatalogue productCatalogue=landingPage.login("testersit32@gmail.com","Rowdy@789");
		MyOrders myOrders=productCatalogue.navigateToMyOrdersPage();
		Boolean match=myOrders.verifyOrdersProducts(ProductName);
		Assert.assertTrue(match);
		
	}

	@DataProvider(name="testData")
	
	public Object[][] getData() throws IOException{
//		HashMap<String,String> hp1=new HashMap<>();
//		hp1.put("email", "testersit32@gmail.com");
//		hp1.put("password", "Rowdy@789");
//		hp1.put("product", "ZARA COAT 3");
//		
//		HashMap<String,String> hp2=new HashMap<>();
//		hp2.put("email", "Reddy1234@gmail.com");
//		hp2.put("password", "Reddy@1234");
//		hp2.put("product", "ADIDAS ORIGINAL");
		
		List<HashMap<String,String>> data=getJsonData(System.getProperty("user.dir")+"\\testData\\PurchaseOrder.json");
		
		return new Object[][] {{data.get(0)},{data.get(1)}};
	}
	
}
