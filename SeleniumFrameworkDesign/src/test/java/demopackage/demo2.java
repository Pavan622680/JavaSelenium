package demopackage;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class demo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String wanteditem="Hero Hoodie";
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://magento.softwaretestingboard.com");
		addToCart(driver,wanteditem);
		
	}
	public static void addToCart(WebDriver driver,String wanteditem)
	{
		List<WebElement> products=driver.findElements(By.cssSelector(".product-item-name"));
		for(int i=0;i<products.size();i++)
		{
			String filterproduct=products.get(i).getText();
			//String wanteditem = driver.findElement(By.xpath("//a[@title='Hero Hoodie']")).getText();
			System.out.println(filterproduct);
			if(wanteditem.equals(filterproduct))
			{
				products.get(i).findElement(By.xpath("//div[text()='S']")).click();
				products.get(i).findElement(By.xpath("//button[@title='Add to Cart']")).click();
			}
		}
	}

}
