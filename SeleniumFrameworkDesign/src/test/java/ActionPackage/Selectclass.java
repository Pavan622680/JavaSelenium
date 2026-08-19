package ActionPackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Selectclass {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://practice.expandtesting.com/dropdown");
		WebElement a=driver.findElement(By.cssSelector("#dropdown"));
		Select s=new Select(a);
		s.selectByVisibleText("Option 1");
		WebElement b=driver.findElement(By.cssSelector("#elementsPerPageSelect"));
		Select e=new Select(b);
		e.selectByValue("50");
		WebElement c=driver.findElement(By.cssSelector("#country"));
		Select l=new Select(c);
		l.selectByIndex(14);
	}

}
