package utils;

import org.testng.*;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import Base.BaseTest;

public class TestListener extends BaseTest implements ITestListener {

   /* @Override
    public void onTestFailure(ITestResult result) {
        WebDriver driver = null;
		ScreenshotUtil.captureScreenshot1(
            driver, result.getName());
    }*/
    
    static ExtentReports extent = ExtentManager.getInstance();
    static ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.pass("Test Passed");
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
    
    
}