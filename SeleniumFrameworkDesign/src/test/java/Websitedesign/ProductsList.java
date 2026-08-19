package Websitedesign;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductsList {
     WebDriver driver;
     public ProductsList(WebDriver driver) {
    	 this.driver=driver;
     	PageFactory.initElements(driver,this);
     }
   
     @FindBy(css=".card-body h5 b")
     List<WebElement> productslist;
     @FindBy(xpath="//button[text()=' Add To Cart']")
     List<WebElement> addtocart;
     @FindBy(xpath="//button[contains(text(),'Cart')]/parent::li")
     WebElement cartbtn;


	public void SelectionOfProducts(String wanteditems) throws InterruptedException {
		for(int i=0;i<productslist.size();i++)
	        {
	        	String product=productslist.get(i).getText();
	        	if(wanteditems.contains(product))
	        	{
	        		addtocart.get(i).click();
	        		Thread.sleep(1000);
	        	}
	        }
	}
	public CartPage CartSelection() {
		cartbtn.click();
		CartPage cartpage=new CartPage(driver);
		return cartpage;
	}


}
