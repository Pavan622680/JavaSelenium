package com.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.ui.utility.BrowserUtility;

public class LoginPage extends BrowserUtility{
	By EMAIL=By.id("email");
	By PASSWORD=By.id("passwd");
	By SUBMIT_LOGIN=By.id("SubmitLogin");
	public LoginPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

  public MyAccountPage doLoginWith(String email,String password) {
	  sendKeys(EMAIL,email);
	  sendKeys(PASSWORD,password);
	  clickOn(SUBMIT_LOGIN);
	  MyAccountPage myAccountPage=new MyAccountPage(getDriver());
	  return myAccountPage;
  }

}
