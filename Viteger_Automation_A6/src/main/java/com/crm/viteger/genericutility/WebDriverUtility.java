package com.crm.viteger.genericutility;

import java.io.File;
import java.io.IOException;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class WebDriverUtility 
{
	/**
	 * Thus method will maximize the window
	 * @param driver
	 */
	public void maximize(WebDriver driver)
	{
		driver.manage().window().maximize();
	}
	
	/**
	 * This method will minimize the window
	 * @param driver
	 */
	public void minimize(WebDriver driver)
	{
		driver.manage().window().minimize();
	}
	
	/**
	 * This method will perform  mouse hover actions  on web element
	 * @param driver
	 * @param element
	 */
	public void mousehoverAction(WebDriver driver,WebElement element)
	{
		Actions act=new Actions(driver);
		act.moveToElement(element).perform();
		
	}
	
	/**
	 * This method will perform scroll to element actions on web element
	 * @param driver
	 * @param element
	 */
	public void scrollToElement(WebDriver driver,WebElement element)
	{
		Actions act=new Actions(driver);
		act.scrollToElement(element).perform();
		
	}
	
	/**
	 * this method will perform scrollBy actions on web element
	 * @param driver
	 * @param x
	 * @param y
	 */
	public void scrollBy(WebDriver driver,int x,int y)
	{
		Actions act=new Actions(driver);
		act.scrollByAmount(x,y).perform();	
	}
	
	/**
	 * this method will perform draganddrop action according to requirement on web element
	 * @param driver
	 * @param src
	 * @param tar
	 */
	public void dragAndDrop(WebDriver driver,WebElement src,WebElement tar)
	{
		Actions act=new Actions(driver);
		act.dragAndDrop(src,tar).perform();	
	}
	
	/**
	 * This method will perform right click on web element 
	 * @param driver
	 * @param element
	 */
	public void rightClick(WebDriver driver,WebElement element)
	{
		Actions act=new Actions(driver);
		act.contextClick(element).perform();	
	}
	
	/**
	 * this method will perform double click on web element
	 * @param driver
	 * @param element
	 */
	public void doubleClick(WebDriver driver,WebElement element)
	{
		Actions act=new Actions(driver);
		act.doubleClick(element).perform();	
	}
	
	/**
	 * This method will perform click and hold action on web element
	 * @param driver
	 * @param element
	 */
	public void clickAndHold(WebDriver driver,WebElement element)
	{
		Actions act=new Actions(driver);
		act.clickAndHold(element).perform();		
	}
	
	/**
	 * this method will perform release action on web element
	 * @param driver
	 * @param element
	 */
	public void release(WebDriver driver,WebElement element)
	{
		Actions act=new Actions(driver);
		act.release(element).perform();	
	}
	
	/**
	 * This method will switch to frame as per the index 
	 * @param driver
	 * @param index
	 */
	public void switchTo(WebDriver driver,int index)
	{
		driver.switchTo().frame(index);
	}
	
	/**
	 * This method will switch to frame as per the name or id
	 * @param driver
	 * @param name or id
	 */
	public void switchTo(WebDriver driver,String nameorid)
	{
		driver.switchTo().frame(nameorid);
	}
	
	/**
	 * This method will switch to frame as per the element
	 * @param driver
	 * @param element
	 */
	public void switchTo(WebDriver driver,WebElement element)
	{
		driver.switchTo().frame(element);
	}
	
	/**
	 * 	This method will select the drop down by index 
	 * @param element
	 * @param index
	 */
	public void selectByDropDown(WebElement element,int index)
	{
		Select sel=new Select(element);
		sel.selectByIndex(index);
	}
	
	/**
	 * This method will select the drop down by string value and return to the caller
	 * @param element
	 * @param value
	 */
	public void selectByDropDown(WebElement element,String value)
	{
		Select sel=new Select(element);
		sel.selectByValue(value);
	}
	
	/**
	 * THis method will select the drop down by text
	 * @param text
	 * @param element
	 */
	public void selectByDropDown(String text,WebElement element)
	{
		Select sel=new Select(element);
		sel.selectByVisibleText(text);
	}
	
	/**
	 * This method will switch to alert and handle the alert popup on window
	 * @param driver
	 * @return
	 */
	public Alert switchToAlert(WebDriver driver)
	{
		return driver.switchTo().alert();
	}
	
	/**
	 * this method will pass window id from multiple window using window-handles
	 * @param driver
	 * @param expUrl
	 */
	public void switchToWindow(WebDriver driver, String expUrl)
	{
		Set<String>allwindowids=driver.getWindowHandles();
		for(String id:allwindowids)
		{
			driver.switchTo().window(id);
			String actualUrl=driver.getCurrentUrl();
			if(actualUrl.contains(expUrl))
				break;
		}
	}
	
	/**
	 * this method will get title from multiple window using window-handles
	 * @param driver
	 * @param expTitle
	 */
	public void switchToWindow(String expTitle,WebDriver driver)
	{
		Set<String>allwindowids=driver.getWindowHandles();
		for(String id:allwindowids)
		{
			driver.switchTo().window(id);
			String actualUrl=driver.getCurrentUrl();
			if(actualUrl.contains(expTitle))
				break;
		}
	}
	
	/**
	 * This method will take screenshot for failed test-scripts
	 * @param driver
	 * @throws IOException
	 */
	public void getScreenshot(WebDriver driver) throws IOException
	{
		JavaUtility jutil=new JavaUtility();
		TakesScreenshot ts= (TakesScreenshot)driver;
		File temp=ts.getScreenshotAs(OutputType.FILE);
		File dest=new File("./Screenshots/"+jutil.getSystemDateAndTime()+"png");
		FileHandler.copy(temp, dest);
	}

}
