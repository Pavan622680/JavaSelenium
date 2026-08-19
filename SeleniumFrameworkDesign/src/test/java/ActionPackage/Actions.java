package ActionPackage;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Actions {

	public static void main(String[] args) {
		String[] fruits= {"Cherry","Grape","Banana"};
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationcentral.com/demo/multi_select_dropdown.html");
		driver.findElement(By.cssSelector("#dropdown-toggle")).click();
		List<WebElement> dropdownval=driver.findElements(By.xpath("//ul[@id='dropdown-menu']/li"));
        for(WebElement val:dropdownval) {
        	String fruit=val.getText();
        	List<String> fruitlist=Arrays.asList(fruits);
        	if(fruitlist.contains(fruit)) {
        		val.click();      		
        	}
        }
        
	}

}
