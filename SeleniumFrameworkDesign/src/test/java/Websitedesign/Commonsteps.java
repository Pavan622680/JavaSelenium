package Websitedesign;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Commonsteps {
    WebDriver driver;
	public Commonsteps(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(css="body")
    WebElement Scroll;
	
	public void waitForElement(WebElement element) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		Scroll.sendKeys(Keys.CONTROL, Keys.END); 
		//((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",element);
		//wait.until(ExpectedConditions.visibilityOf(element));
	}
	
}
