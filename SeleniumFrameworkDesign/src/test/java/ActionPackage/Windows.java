package ActionPackage;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Windows {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.tutorialspoint.com/selenium/practice/browser-windows.php");
		List<WebElement> tabs=driver.findElements(By.xpath("//button[@class='btn btn-primary']"));
		for(WebElement tab:tabs)
		{
			tab.click();
		}
		Set<String> windows=driver.getWindowHandles();
		Iterator<String> it=windows.iterator();
		while(it.hasNext())
		{
			driver.switchTo().window(it.next());
		}
		String textmsg=driver.findElement(By.xpath("//div[@class='row d-flex justify-content-center logindiv bg-white rounded']")).getText();
	    System.out.println(textmsg);
	    driver.close();
	    
	}

}
