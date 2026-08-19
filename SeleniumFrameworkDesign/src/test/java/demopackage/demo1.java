package demopackage;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class demo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://magento.softwaretestingboard.com");
		WebElement footer=driver.findElement(By.xpath("//div[@class='footer content']"));
		List<WebElement> links=footer.findElements(By.tagName("a"));
		//System.out.println(footer.findElements(By.tagName("a")).size());
		for(int i=0;i<links.size();i++)
		{
			String ab = Keys.chord(Keys.CONTROL,Keys.ENTER);
			//links.get(i).sendKeys(ab);
			footer.findElements(By.tagName("a")).get(i).sendKeys(ab);
		}
		 Set<String> windows = driver.getWindowHandles();
		 Iterator<String> it= windows.iterator();
		 while(it.hasNext())
		 {
			 driver.switchTo().window(it.next());
			 System.out.println(driver.getTitle());
			 driver.close();
		 }

	}

}
