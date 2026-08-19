package pavanacademy.pageobjects;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Eg2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
//		driver.findElement(By.xpath("//*[@class='jumbotron text-center header_style']/a[2]")).click();
//		String email=driver.findElement(By.xpath("//p[@class='im-para red']")).getText().split("at")[1].trim().split(" ")[0];
//		System.out.println(email);
//		driver.findElement(By.xpath("//a[@class='theme-btn register-btn']")).click();
//		driver.findElement(By.cssSelector("input#email")).sendKeys(email);
//		driver.findElement(By.cssSelector("#otp-login-btn")).click();
		driver.findElement(By.xpath("//div[@id='gf-BIG']"));
		System.out.println(driver.findElements(By.tagName("a")).size());
		WebElement footdriver=driver.findElement(By.xpath("//table[@class='gf-t']"));
		WebElement columndriver =footdriver.findElement(By.xpath("//tbody/tr/td[1]/ul"));
		int a=columndriver.findElements(By.tagName("a")).size();
		
		for(int i=1;i<a;i++)
		{
			String ab = Keys.chord(Keys.CONTROL,Keys.ENTER);
			
			columndriver.findElements(By.tagName("a")).get(i).sendKeys(ab);
		}
		Set<String> windows=driver.getWindowHandles();
		Iterator<String> it=windows.iterator();
		while(it.hasNext())
		{
			driver.switchTo().window(it.next());
			System.out.println(driver.getTitle());
			driver.close();
	    }
		
		//driver.close();
		
		

	}

}
