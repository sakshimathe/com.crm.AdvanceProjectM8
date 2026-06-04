package com.crm.Listners;

import java.io.File;
import java.io.IOException;

import org.checkerframework.common.reflection.qual.GetMethod;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.crm.BaseClass.baseClass;

import FileUtility.Screenshot;

public class withScreenshot implements ITestListener{
	
	@Override
	public void onTestStart(ITestResult result) 
	{
		Reporter.log("onTestStart",true);
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		Reporter.log("onTestSuccess",true);
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String name = result.getMethod().getMethodName();
		System.out.println("name of the method getting fail:"+name);
		WebDriver driver=baseClass.driver;
		Reporter.log("onTestFailure",true);
		TakesScreenshot ts=(TakesScreenshot)driver;
		File from=ts.getScreenshotAs(OutputType.FILE);
	String dynamicName = com.crm.javaUtility.Screenshot.dyanaicNameWithDateAndTime(name);
		File to=new File("./src/test/resources/screenshot/"+dynamicName+".png");
		
		
			try {
				FileHandler.copy(from,to);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		
		
	
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		Reporter.log(" onTestSkipped",true);
		
	}

	@Override
	public void onStart(ITestContext context) {
		Reporter.log("onStart",true);
		
	}

	@Override
	public void onFinish(ITestContext context) {
		Reporter.log("onFinish",true);
		
	}
	
	
	
	
	
	

}
