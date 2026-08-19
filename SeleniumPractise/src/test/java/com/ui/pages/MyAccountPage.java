package com.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.ui.utility.BrowserUtility;

public class MyAccountPage extends BrowserUtility{
    By USER_NAME=By.xpath("//a[@title='View my customer account']");
    By Dresses = By.xpath("(//a[@title='Dresses'])[2]");
    String dressName= "Printed Summer Dress";
    By outfitName=By.xpath("(//h5/a[@title='Printed Summer Dress'])[2]");
    By moreBtn=By.xpath("(//h5/a[@title='Printed Summer Dress'])[2]//parent::h5//parent::div/div[2]/a");
	public MyAccountPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	public String getUsername() {
		return getText(USER_NAME);
	}

	public MorePage goToMore() {
		clickOn(Dresses);
		String topName=getText(outfitName);
		if(topName.equalsIgnoreCase(dressName)) {
			clickOn(outfitName);
		}
		MorePage morePage=new MorePage(getDriver());
		return morePage;
	}

}
