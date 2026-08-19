package Websitedesign;

import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class CartPage extends Commonsteps{
	WebDriver driver;
    public CartPage(WebDriver driver) {
    	super(driver);
   	 this.driver=driver;
    	PageFactory.initElements(driver,this);
    }
    
    @FindBy(css=".cartSection h3")
    List<WebElement> cartlist;
    
    @FindBy(css=".totalRow button")
    WebElement Checkoutbtn;
    
    public void VerifyCartItems(String wanteditems) {
    	for(int i=0;i<cartlist.size();i++)
          {
          	String cartitems=cartlist.get(i).getText();
          	Assert.assertTrue(wanteditems.contains(cartitems));
          }
		
    }
    
    public PaymentPage NavigateToCheckOutPage() throws InterruptedException {
      Thread.sleep(2000);
      waitForElement(Checkoutbtn);
      Checkoutbtn.click();
      PaymentPage paymentpage=new PaymentPage(driver);
      return paymentpage;
    }

	
}
