package com.ui.tests;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.openqa.selenium.remote.Browser.*;

import com.ui.pages.HomePage;
import com.ui.pages.LoginPage;
import com.ui.utility.BrowserUtility;

import static junit.framework.Assert.*;

public class Login {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		HomePage hp=new HomePage(CHROME);
		//String username=hp.goToLoginPage().doLoginWith("fipori7406@emaxasp.com", "Password@32").getUsername();
		hp.goToLoginPage().doLoginWith("fipori7406@emaxasp.com", "Password@32").goToMore();
		//assertEquals(username, "Suman Royal");
		
		
		
		
//		BrowserUtility bu=new BrowserUtility(driver);
//		bu.goToWebsite("https://www.automationpractice.pl/index.php?");
//		WebElement loginbtn=driver.findElement(By.xpath("//a[contains(text(),'Sign')]"));
//		bu.clickOn(loginbtn);
//		WebElement email=driver.findElement(By.id("email"));
//		WebElement password=driver.findElement(By.id("passwd"));
//		bu.sendKeys(email, "fipori7406@emaxasp.com");
//		bu.sendKeys(password, "Password@32");
//		WebElement SubmitLogin=driver.findElement(By.id("SubmitLogin"));
//		bu.clickOn(SubmitLogin);
		
		
		
		
		
//		driver.get("https://www.automationpractice.pl/index.php?");
//		driver.manage().window().maximize();
//		driver.findElement(By.xpath("//a[@class='login']")).click();
//		driver.findElement(By.id("email")).sendKeys("fipori7406@emaxasp.com");
//		driver.findElement(By.id("passwd")).sendKeys("Password@32");
//		driver.findElement(By.id("SubmitLogin")).click();

	}

}
