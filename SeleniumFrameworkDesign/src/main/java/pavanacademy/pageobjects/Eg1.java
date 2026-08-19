package pavanacademy.pageobjects;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Eg1 {
	public static void main(String[] args) throws InterruptedException {
		 WebDriver driver= new ChromeDriver();
		 driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		 driver.manage().window().maximize();
		 driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		 List<WebElement> links =driver.findElements(By.cssSelector("li[class='gf-li'] a"));
		 SoftAssert a = new SoftAssert();
		 for(WebElement link:links)
		 {
			 String url = link.getAttribute("href");
			 HttpURLConnection conn = (HttpURLConnection)new URL(url).openConnection();
			 conn.setRequestMethod("HEAD");
			 conn.connect();
			 int respcode = conn.getResponseCode();
			 a.assertTrue(respcode<400,"the link with Text"+link.getText()+"is broken with code" +respcode);
		 }
		 
		 a.assertAll();
  }
}
