package Websitedesign;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PaymentPage extends Commonsteps {
	WebDriver driver;

	public PaymentPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".form-group input")
	WebElement countryfld;

	@FindBy(xpath = "//button[contains(@class,'ta-item')]/span")
	List<WebElement> countries;

	@FindBy(xpath = "//a[contains(@class,'action__submit')]")
	WebElement submitbtn;

	@FindBy(xpath = "//h1[@class='hero-primary']")
	WebElement successmsg;

	public void Paymentdetails(String countrywanted) throws InterruptedException {
		countryfld.sendKeys(countrywanted);
		for (int i = 0; i < countries.size(); i++) {
			String country = countries.get(i).getText();
			if (country.equalsIgnoreCase(countrywanted)) {
				Thread.sleep(2000);
				countries.get(i).click();
			}
		}
		Thread.sleep(2000);
		waitForElement(submitbtn);
		submitbtn.click();
	}

	public String successmessage() {
	   waitForElement(successmsg);
       String getsuccessmsg=successmsg.getText();
       return getsuccessmsg;
  }

}
