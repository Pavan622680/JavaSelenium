package Websitedesign;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginPage extends Basetest{
    WebDriver driver;
	public loginPage(WebDriver driver) {
		this.driver=driver;
    	PageFactory.initElements(driver,this);
	}
	@FindBy(id="userEmail")
	WebElement usermail;
	@FindBy(id="userPassword")
	WebElement pwd;
	@FindBy(id="login")
	WebElement loginbtn;
	
	
	public ProductsList login(String username,String password){
		usermail.sendKeys(username);
		pwd.sendKeys(password);
		loginbtn.click();
		ProductsList products=new ProductsList(driver);
		return products;
	}
	
	public void navigate() {
		driver.get("https://rahulshettyacademy.com/client");
		
	}

}
