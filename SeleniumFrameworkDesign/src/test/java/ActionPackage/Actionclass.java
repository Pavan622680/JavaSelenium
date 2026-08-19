package ActionPackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Actionclass {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.tutorialspoint.com/selenium/practice/buttons.php");
		Actions a=new Actions(driver);
		WebElement click=driver.findElement(By.cssSelector(".btn-primary"));		
		a.moveToElement(click).click().build().perform();
		WebElement doubleclick=driver.findElement(By.cssSelector(".btn-success"));
		a.moveToElement(doubleclick).doubleClick().build().perform();
		WebElement rightclick=driver.findElement(By.cssSelector(".btn-secondary"));
		a.moveToElement(rightclick).contextClick().build().perform();	

	}

}
