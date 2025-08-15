package com.crm.viteger.genericutility;

import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.Status;

public class ListenerUtility extends BaseClass  implements ITestListener
{
	@Override
	public void onTestStart(ITestResult result)
	{
		test=ereport.createTest(result.getName());
		test.log(Status.INFO, "execution will started");
	}

	@Override
	public void onTestFailure(ITestResult result) 
	{
		test.log(Status.FAIL, "execution script failed");
		TakesScreenshot ts=(TakesScreenshot)driver;
		test.addScreenCaptureFromBase64String(ts.getScreenshotAs(OutputType.BASE64));
		
		try
		{
			wutil.getScreenshot(driver);
		} 
		catch (IOException e) 
		{
			e.printStackTrace();
		}
	}
	


}
