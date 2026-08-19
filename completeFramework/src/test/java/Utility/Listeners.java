package Utility;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;



public class Listeners implements ITestListener{
	ExtentTest test;
	ExtentReports extent=ExtentReporter.getReportObject();
	public void onTestStart(ITestResult result) {
	   test= extent.createTest(result.getMethod().getMethodName());
	    
	  }
	public void onTestSuccess(ITestResult result) {
	    test.log(Status.PASS, "test passed");
	    
	  }
	
	public void onTestFailure(ITestResult result) {
	    test.log(Status.FAIL, result.getThrowable());
	    
	  }
}
