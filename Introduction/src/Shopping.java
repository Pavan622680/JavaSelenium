import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;



public class Shopping {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] Items= {"Cucumber","Brocolli","Beetroot"};
		String promocode="rahulshettyacademy";
		String successcode ="Code applied ..!";
       WebDriver driver=new ChromeDriver();
       driver.manage().window().maximize();
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
       driver.get("https://rahulshettyacademy.com/seleniumPractise/");
       selectedItems(driver,Items);
       checkOut(driver,promocode,successcode);
       //Actions a=new Actions(driver);
       
	}
	  public static void selectedItems(WebDriver driver,String[] Items) {
       List<WebElement> products=driver.findElements(By.xpath("//h4[@class='product-name']"));
       for(int i=0;i<products.size();i++)
       {
    	   String[] names=products.get(i).getText().split("-");
    	   String name=names[0].trim();
    	   List ItemsList=Arrays.asList(Items);
    	   if(ItemsList.contains(name))
    	   {
    		   driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
    	   }
    	   
       }
	}
	  public static void checkOut(WebDriver driver,String promocode,String successcode)
	  {
		  driver.findElement(By.xpath("//a[@class='cart-icon']")).click();
		  driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();
		  driver.findElement(By.cssSelector(".promoCode")).sendKeys(promocode);
		  driver.findElement(By.cssSelector(".promoBtn")).click();
		  String successmsg=driver.findElement(By.cssSelector(".promoInfo")).getText();
		  System.out.println(successmsg);
		  if(successmsg.contains(successcode))
		  {
		     driver.findElement(By.xpath("//button[text()='Place Order']")).click();
	      }
	  }

}
