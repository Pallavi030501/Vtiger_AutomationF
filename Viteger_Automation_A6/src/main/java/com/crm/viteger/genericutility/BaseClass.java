package com.crm.viteger.genericutility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.crm.viteger.objectrepository.HomePage;
import com.crm.viteger.objectrepository.LoginPage;

public class BaseClass 
{
	public static ExtentTest test;
	public static ExtentReports ereport;
	public static FileUtility futil= new FileUtility();
	public static JavaUtility jutil=new JavaUtility();
	public static WebDriverUtility wutil= new WebDriverUtility();
	public static ExcelUtilility eutil=new ExcelUtilility();
	public static WebDriver driver;
	
	@BeforeSuite
	public void reportconfig()
	{
		ExtentSparkReporter spark=new ExtentSparkReporter("./HTML_reports/ExtentReports_"+jutil.getSystemDateAndTime()+".html");
		ereport =new ExtentReports();
		ereport.attachReporter(spark);
	}
	@BeforeClass
	public void openBrowser() throws IOException
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(futil.getDataFromproperty("url"));
	}
	
	@BeforeMethod
	public void login() throws IOException
	{
		LoginPage lp=new LoginPage(driver);
		lp.getUsernmaeTextField().sendKeys(futil.getDataFromproperty("username"));
		lp.getPasswordTextField().sendKeys(futil.getDataFromproperty("password"));
		lp.getLoginButton().click();
	}
	
	@AfterMethod
	public void logout()
	{
		HomePage hp=new HomePage(driver);
		wutil.mousehoverAction(driver, hp.getProfileIcon());
		hp.getSignoutLink().click();
	}
	
	
	
	@AfterClass
	public void closeBrowser()
	{
		driver.quit();
	}
	@AfterSuite
	public void reportbackup()
	{
		ereport.flush();
	}


}
