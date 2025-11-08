package com.crm.ExpressVisa.GenericLibrary;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.ExpressVisa.ObjectRepository.Homepage;
import com.ExpressVisa.ObjectRepository.LoginPage;

public class BaseClass {
 public static WebDriver driver;
 FileUtility f=new FileUtility();
 SeleniumUtility sutil=new SeleniumUtility();
	 @Test
	@BeforeSuite
	public void DatabaseConnection()
	{
		Reporter.log("Database connected",true);
	}
	 @Parameters("browser")
  @BeforeTest
  public void LaunchBrowser(@Optional("chrome") String BROWSER) throws IOException
  {  
	   if (BROWSER.equals("chrome")) {
		   driver =new ChromeDriver();
	} 
	   else if (BROWSER.equals("firefox")) {
		driver=new FirefoxDriver();
	}
	   else if (BROWSER.equals("edge")) {
		driver=new EdgeDriver();
	}
	   else {
		   driver =new ChromeDriver();
	}
	  
	  sutil.maximize(driver);
	  sutil.implicit(driver);
	  String URL = f.readDataFromProperty("url");
	  sutil.NavigateToAppication(driver, URL);
	  Reporter.log("Browser Launched",true);
  }
  @BeforeMethod
  public void LoginToVtiger() throws IOException
  { 
	  
	  String UN = f.readDataFromProperty("username");
	 String PWD = f.readDataFromProperty("password");
	 LoginPage lp=new LoginPage(driver);
	 lp.login(driver, UN, PWD);
	 Reporter.log("Login Successfully",true);
  }
  
  
 
  @AfterMethod
  public void LogoutToVtiger()
  { 
	  Homepage hp=new Homepage(driver);
	  WebElement element = hp.getLogouticon();
	 sutil.mouseover(driver, element);
	 hp.getSignout().click();
	  Reporter.log("Logout Successfully",true);
  }
  @AfterTest
  public void CloseBrowser()
  {
	  sutil.closeBrowser(driver);
	  Reporter.log("Browser Closed",true);
  }
  @AfterSuite
  public void DatabaseDisconnect()
  {
	  Reporter.log("Database disconnected",true); 
  }
}
