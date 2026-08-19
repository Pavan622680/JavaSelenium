package demopackage;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class demo6 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://tutorialsninja.com/demo/");
		List<WebElement> items=driver.findElements(By.xpath("//div[@class='image']/following-sibling::div[@class='caption']/h4"));
		for(int i=0;i<items.size();i++)
		{
			String text=items.get(i).getText();
			System.out.println(text);
			if(text.equals("iPhone"))
			{
				driver.findElements(By.xpath("//div[@class='image']/following-sibling::div[@class='button-group']/button[1]")).get(i).click();
			}
		}

	}

}
