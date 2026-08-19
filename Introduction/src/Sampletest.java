import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;



public class Sampletest {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("window.chrome.driver", "C:\\Users\\Parnika\\Downloads\\chromedriver-win64\\chromedriver-win64");
	     WebDriver driver = new ChromeDriver();
	     //driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
	     driver.manage().window().maximize();
	     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	     driver.get("https://www.youtube.com/");
	     driver.findElement(By.cssSelector("input[class*='yt-searchbox-input']")).sendKeys("Virat Practise Videos");
	     driver.findElement(By.xpath("//button[@title='Search']")).click();
	     
	     
	     //driver.close();
	     

	}

}




//for(int i=0;i<=products.size();i++)
//{
//	
//	String name= products.get(i).getText();
//    if(name.contains("ADIDAS ORIGINAL"))
//    {
//	  driver.findElements(By.cssSelector(".card-body button:last-of-type")).get(i).click();
//    }
//}
