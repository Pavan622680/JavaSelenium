package demopackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class demo5 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://practice.expandtesting.com/login");
		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		js.executeScript("window.scrollBy(0,1500)");
		driver.findElement(By.cssSelector("input[id='username']")).sendKeys("rtyuioiuytf");
		driver.findElement(By.cssSelector("input[id='password']")).sendKeys("SuperSecretPassword!");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		String successmsg=driver.findElement(By.id("flash")).getText();
		if(successmsg.equals("Your username is invalid!"))
		{
			System.out.println("true");
		}
//		Assert.assertTrue(driver.findElement(By.xpath("//a[@href='/logout']")).isDisplayed());
		Assert.assertEquals(successmsg, "Your username is invalid!");
		
		
		
		
		
		
//		String title=driver.getTitle();
//		if(title.equals("Google"))
//		{
//			System.out.println("true");
//		}
//		else
//		{
//			System.out.println("false");
//		}
//
//		String url=driver.getCurrentUrl();
//		if(url.contains("google.com"))
//		{
//			System.out.println("true");
//		}
//		else
//		{
//			System.out.println("false");
//		}
	}

}
