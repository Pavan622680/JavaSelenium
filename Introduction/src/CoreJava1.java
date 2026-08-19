import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CoreJava1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("window.chrome.driver", "C:\\Users\\Parnika\\Downloads\\chromedriver-win64\\chromedriver-win64");
	     WebDriver driver = new ChromeDriver();
	     driver.manage().window().maximize();
	     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	     driver.get("https://rahulshettyacademy.com/locatorspractice/");
	     driver.findElement(By.id("inputUsername")).sendKeys("Pavan");
	     driver.findElement(By.name("inputPassword")).sendKeys("Pain@789");
	     //driver.close();
	     driver.findElement(By.className("signInBtn")).click();
	     System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
	     driver.findElement(By.linkText("Forgot your password?")).click();
	     driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("John");
	     driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("john@rsa.com");
	     driver.findElement(By.cssSelector("input[placeholder='Email']")).clear();
	     driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("john@gmail.com");
	     Thread.sleep(3000);
	     driver.close();
	     
	}

}
