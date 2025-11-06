package generatereport;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import utilities.ExtendReportUtility;

public class Listeners implements ITestListener // ITestListener is an Interface
{
	ExtentTest test;

	ExtentReports extent = ExtendReportUtility.createExtentReports();// returned ExtentReports is got here as extent
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();// threadlocal for smooth execution while running
																		// multiple methods

	public void onTestStart(ITestResult result) // calls when test methods starts
	{
		ITestListener.super.onTestStart(result);// XML thru we're running, in a class we've different methods , to get
												// that we use onTestStart
		// super is used coz getting from parent class
		test = extent.createTest(result.getMethod().getMethodName());
		extentTest.set(test);
	}

	public void onTestSuccess(ITestResult result) // called when test method passess
	{
		ITestListener.super.onTestSuccess(result);
		extentTest.get().log(Status.PASS, "Test Passed");
	}

	public void onTestFailure(ITestResult result) // called when test method fails
	{
		ITestListener.super.onTestFailure(result);
		extentTest.get().log(Status.FAIL, "Test Failed");
		extentTest.get().fail(result.getThrowable());
		WebDriver driver = null;
		String testMethodName = result.getMethod().getMethodName();
		try {
			driver = (WebDriver) result.getTestClass().getRealClass().getDeclaredField("driver")
					.get(result.getInstance());
		} catch (IllegalArgumentException e) {

			e.printStackTrace(); // printStackTrace--why the method failed
		} catch (IllegalAccessException e) {

			e.printStackTrace();
		} catch (NoSuchFieldException e) {

			e.printStackTrace();
		} catch (SecurityException e) {

			e.printStackTrace();
		}
		try {
			driver = (WebDriver) result.getTestClass().getRealClass().getDeclaredField("driver")
					.get(result.getInstance());
		} catch (Exception e) {

		}
	}

	public void onTestSkipped(ITestResult result) // called when test method is skipped
	{
		ITestListener.super.onTestSkipped(result);
		extentTest.get().log(Status.SKIP, "Test Skipped");
		String testMethodName = result.getMethod().getMethodName();
	}

	public void onTestFailedButWithinSuccessPercentage(ITestResult result) // called when test method fails within
																			// success percentage
	{

		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	public void onTestFailedWithTimeOut(ITestResult result) {
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	public void onStart(ITestContext context) // called before test method starts
	{
		ITestListener.super.onStart(context);
	}

	public void onFinish(ITestContext context) // called after test method finishes
	{
		ITestListener.super.onFinish(context);
		extent.flush();// if flush is not called report wont be generated--//!!!flush method is used to
						// generate the report
	}
}
