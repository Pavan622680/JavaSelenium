import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
public class FirstClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("window.chrome.driver", "C:\\Users\\Parnika\\Downloads\\chromedriver-win64\\chromedriver-win64");
     WebDriver driver = new ChromeDriver();
     driver.get("https://rahulshettyacademy.com");
     System.out.println(driver.getTitle());
     System.out.println(driver.getCurrentUrl());
     driver.close();
     
     
	}

}




//package pavanacademy;
//
//import java.time.Duration;
//import java.util.List;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.Assert;
//
//import io.github.bonigarcia.wdm.WebDriverManager;
//import pavanacademy.pageobjects.LandingPage;
//
//public class StandAloneTest {
//
//	public static void main(String[] args) throws InterruptedException {
//		// TODO Auto-generated method stub
//      
//		String ProductName = "ZARA COAT 3";
//		WebDriverManager.chromedriver().setup();
//		WebDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		driver.get("https://rahulshettyacademy.com/client");
//		LandingPage landingPage = new LandingPage(driver);
//		
//		driver.findElement(By.id("userEmail")).sendKeys("testersit32@gmail.com");
//		driver.findElement(By.id("userPassword")).sendKeys("Rowdy@789");
//		driver.findElement(By.id("login")).click();
//		
//		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
//		
//		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
//	
//		WebElement prod = products.stream().filter(product->
//		product.findElement(By.cssSelector("b")).getText().equals(ProductName)).findFirst().orElse(null);
//		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
//		
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
//		//wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
//		//performance issue if we use above wait condition
//		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
//		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
//		List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
//		Boolean match = cartProducts.stream().anyMatch(cartProduct->cartProduct.getText().equalsIgnoreCase(ProductName));
//		Assert.assertTrue(match);
//		driver.findElement(By.cssSelector(".totalRow button")).click();
//		Actions a = new Actions(driver);
//		a.sendKeys(driver.findElement(By.cssSelector(".form-group input")), "india").build().perform();
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
//		
//		driver.findElement(By.cssSelector(".ta-item:nth-of-type(2)")).click();
//		driver.findElement(By.cssSelector(".action__submit")).click();
//		String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
//		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
//		
//		
//		//driver.close();
//		
//		
//		
//		
//		
//	}
//
//}
//
