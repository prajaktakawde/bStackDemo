package com.bStack.TestListeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class ExtentITestNGListeners implements ITestListener {
	
	ExtentReports extent = new ExtentReports();
	//ExtentReports extent = new ExtentManager.getInstance();
	ThreadLocal<ExtentTest> parentTest = new ThreadLocal<ExtentTest>();
	
	public void onTestStart(ITestResult result) {
		
	ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
	parentTest.set(extentTest);
	}
	
	public void onTestSuccess(ITestResult result) {
		parentTest.get().log(Status.PASS,result.getName()+"Test Case passed");
	}
	
	public void onTestFailure(ITestResult result) {
		parentTest.get().fail("Test Failed" +result.getThrowable().getMessage());
		System.out.println("Test Failure:" +result.getMethod().getMethodName());
		parentTest.get().log(Status.FAIL,result.getName()+"Test Case Failed");
	}
	
	public void onTestSkipped(ITestResult result) {
		parentTest.get().skip("Test Skipped" +result.getThrowable().getMessage());
	}
	
	public void onFinish(ITestContext context) {
		extent.flush();
	}
}