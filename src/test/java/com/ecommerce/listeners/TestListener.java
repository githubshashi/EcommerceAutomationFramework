package com.ecommerce.listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.ecommerce.driver.DriverFactory;
import com.ecommerce.utilities.ScreenshotUtils;

import org.testng.ITestContext;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.ecommerce.utilities.ExtentReportManager;


public class TestListener implements ITestListener {

    
    @Override
    public void onTestFailure(ITestResult result) 
    {

        ExtentReportManager.getTest().fail("Test failed");

        if (result.getThrowable() != null) 
        {
            ExtentReportManager.getTest().fail(result.getThrowable());
        }

        try {
            String screenshotPath =ScreenshotUtils.captureScreenshot(DriverFactory.getDriver(), result.getMethod().getMethodName());
            ExtentReportManager.getTest().fail("Failure screenshot", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
            System.out.println("Screenshot attached to Extent Report");

        } catch (Exception e) 
        {
            ExtentReportManager.getTest().warning("Screenshot capture failed: "+ e.getMessage());
            System.out.println("Screenshot capture failed: "+ e.getMessage());
        }
    }

    
    @Override
    public void onTestSuccess(ITestResult result) {

        ExtentReportManager.getTest().pass("Test passed successfully");

        System.out.println("Test passed: " + result.getName());
    }
   
//----------------------------------------------------
   @Override
    public void onStart(ITestContext context) {

        ExtentReportManager.initReport();
        System.out.println("Test execution started");
    }

    @Override
    public void onTestStart(ITestResult result) {

        String testName = result.getMethod().getMethodName();

        ExtentReportManager.createTest(testName);
        ExtentReportManager.getTest().info("Test execution started");
    }

 

    @Override
    public void onTestSkipped(ITestResult result) {

        ExtentReportManager.getTest().skip("Test skipped");

        if (result.getThrowable() != null) 
        {
            ExtentReportManager.getTest().skip(result.getThrowable());
        }

        System.out.println("Test skipped: " + result.getName());
    }

    @Override
    public void onFinish(ITestContext context) {

        ExtentReportManager.flushReport();
        System.out.println("Test execution finished");
    }
}
