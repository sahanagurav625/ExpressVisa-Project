package com.crm.ExpressVisa.GenericLibrary;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.google.common.io.Files;

public class ListenerImplimentation extends BaseClass  implements ITestListener  {

	public ExtentReports reports;
	public ExtentTest Test;

	@Override
	public void onTestStart(ITestResult result) {
		String methodname = result.getName();
		Test=reports.createTest(methodname);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodname = result.getName();
		Test.log(Status.PASS, methodname+"-->"+"Passed");
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String name = result.getName();
		String methodname = result.getName();
		TakesScreenshot t=(TakesScreenshot) driver;
		File src = t.getScreenshotAs(OutputType.FILE);
		File dest = new File("./Screenshot"+name+".png");
	
		try {
			Files.copy(src,dest);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			Test.log(Status.FAIL, methodname+"-->"+"Failed");
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String methodname = result.getName();
		Test.log(Status.SKIP, methodname+"-->"+"Skipped");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		ExtentSparkReporter report=new ExtentSparkReporter("./ExtentsReports.report.html");
		report.config().setDocumentTitle("ExpressVisa Report");
		report.config().setReportName("ExpressVisa Execution Report");
		report.config().setTheme(Theme.STANDARD);
		 
		 reports=new ExtentReports();
		 reports.attachReporter(report);
		 reports.setSystemInfo("url", "http:/localhost:8888");
		 reports.setSystemInfo("OS", "Windows");
		 reports.setSystemInfo("browser", "chrome");
		 reports.setSystemInfo("Test Engineer", "Sahana Gurav");
	}
	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onFinish(context);
	}
}