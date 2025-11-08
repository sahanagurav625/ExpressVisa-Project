package com.ExpressVisa.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement logouticon;
	 @FindBy(linkText = "Sign Out")
	 private WebElement signout;
 
	 public Homepage(WebDriver driver)
	 {
		 PageFactory.initElements(driver, this);
	 }

	 public WebElement getLogouticon() {
		 return logouticon;
	 }

	 public WebElement getSignout() {
		 return signout;
	 }
	 
}
