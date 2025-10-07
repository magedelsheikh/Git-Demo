package TestComponents;

import MagedAcademy.Resources.ExtentReporterNG;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.IOException;

public class Listeners extends BaseTest implements ITestListener {
    ExtentTest test;
    ExtentReports extent=ExtentReporterNG.GetreportObject();
    ThreadLocal<ExtentTest> extentTest=new ThreadLocal<ExtentTest>(); // to make it thread safe for parallel execution
    @Override
    public void onTestStart(ITestResult result) {
        ITestListener.super.onTestStart(result);
        test =extent.createTest(result.getMethod().getMethodName()); // to grab the ran method name
        extentTest.set(test); // unique thread id (thread local)
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ITestListener.super.onTestFailure(result);
        extentTest.get().fail(result.getThrowable()); // to capture the exception and put inside the report
        try {
            driver= (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
        } catch (Exception e1) {
            e1.printStackTrace();
        }
        // screenshot // Attache the screenshot to the report
        String filepath = null;
        try {
            getScreenshot(result.getMethod().getMethodName(),driver);
        } catch (IOException e) {
            //throw new RuntimeException(e);
            e.printStackTrace();
        }
        extentTest.get().addScreenCaptureFromPath(filepath,result.getMethod().getMethodName());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ITestListener.super.onTestSkipped(result);
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ITestListener.super.onTestSuccess(result);
        extentTest.get().log(Status.PASS,"Test Passed");

    }

    @Override
    public void onTestFailedWithTimeout(ITestResult result) {
        ITestListener.super.onTestFailedWithTimeout(result);
    }

    @Override
    public void onStart(ITestContext context) {
        ITestListener.super.onStart(context);
    }

    @Override
    public void onFinish(ITestContext context) {
        ITestListener.super.onFinish(context);
        extent.flush(); //to Declare the report is done and execution completed
    }
}
