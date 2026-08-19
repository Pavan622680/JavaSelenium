package Websitedesign;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Basetest {
	public WebDriver driver;
     public WebDriver initializedriver() throws IOException {
    	Properties prop=new Properties();
    	FileInputStream fs=new FileInputStream("C://Users//Parnika//eclipse-workspace//SeleniumFrameworkDesign//src//test//java//Websitedesign//GlobalData.properties");
    	prop.load(fs);
    	String browserName =prop.getProperty("browser");
    	if(browserName.equalsIgnoreCase("chrome")) {
    	WebDriverManager.chromedriver().setup();
    	driver=new ChromeDriver();	
     }
    	else if(browserName.equalsIgnoreCase("firefox")) {
    		driver=new FirefoxDriver();
    	}
//    	driver.manage().window().maximize();
// 		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
 		return driver;
  }
       public loginPage launchApplication() throws IOException {
    	   driver=initializedriver();
    	   loginPage login=new loginPage(driver);
   		   login.navigate();
   		   return login;
       }
}
