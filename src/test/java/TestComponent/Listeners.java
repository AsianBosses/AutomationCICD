package TestComponent;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import Resources.ExtentReportNG;

public class Listeners extends BaseTest implements ITestListener {

	ExtentTest test;
	ExtentReports extent = ExtentReportNG.getReportObject();
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();

	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-gernated method stub

		test = extent.createTest(result.getMethod().getMethodName());
		extentTest.set(test);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-gernated method stub
		extentTest.get().log(Status.PASS, "Test has passed");

	}

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-gernated method stub
		extentTest.get().fail(result.getThrowable());

		try {
			driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
			// This will get us the info for the driver

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// Take screenshot
		String filePath = null;
		try {
			filePath = getScreenShot(result.getMethod().getMethodName(), driver); // Get the path of the screenshot
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		extentTest.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-gernated method stub
		System.out.println(result.getMethod().getMethodName() + " test was skipped");
		System.out.println(result.getSkipCausedBy());
		System.out.println(result.getTestContext().toString());
		System.out.println();
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-gernated method stub

	}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-gernated method stub

	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-gernated method stub
		extent.flush();
	}

}
