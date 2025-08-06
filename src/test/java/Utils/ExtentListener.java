package Utils;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import base.BaseTest;

public class ExtentListener implements ITestListener {
	
	ExtentSparkReporter  htmlReporter;
	ExtentReports reports;
	ExtentTest test;

	public ExtentListener() {
        // No-arg constructor
    }
	
	WebDriverUtils wutils = new WebDriverUtils();
	
	public void configureReport()
	{
	
		String timestamp = new SimpleDateFormat("yyyy.mm.dd.hh.mm.ss").format(new Date());
		String reportName = "Nexux" + timestamp + ".html";
		htmlReporter = new ExtentSparkReporter(System.getProperty("user.dir") + "//Reports//" + reportName);
		reports = new ExtentReports();
		reports.attachReporter(htmlReporter);
		
		//add system information/environment info to reports
		reports.setSystemInfo("Project:", "Entara");
		reports.setSystemInfo("Preapared By:", "QA Team");
		reports.setSystemInfo("Reviewed By:", "xyz");
		
		
		//configuration to change look and feel of report
		htmlReporter.config().setDocumentTitle("End to End Registration Testing Report");
		htmlReporter.config().setReportName("Automation Testing Report");
		htmlReporter.config().setTheme(Theme.STANDARD);
		
		
	}
      
	
	//OnStart method is called when any Test starts.
	public void onStart(ITestContext Result)					
	{		
		configureReport();
		System.out.println("On Start method invoked....");
		
		try {
			
			//ScreenRecorderUtil.startRecord("Google Listing Hyper Local API Testing");
			
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	}

	//onFinish method is called after all Tests are executed
	public void onFinish(ITestContext Result) 					
	{		
		System.out.println("On Finished method invoked....");  	
		reports.flush();//it is mandatory to call flush method to ensure information is written to the started reporter.
        
		try {
			
			//ScreenRecorderUtil.stopRecord();
			
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	}		

//	public void onTestFailure(ITestResult result) {
//	   
//		String methodname = result.getMethod().getMethodName();
//	    Throwable message = result.getThrowable();
//
//	    
//	    test = reports.createTest(methodname);  
//	    
//	    Reporter.log(methodname + " TestScript Is Fail: " + message, true);
//	    test.log(Status.FAIL, methodname + " TestScript is Fail");
//
//	    try {
//	        String path = wutils.screenshotwebpage1(BaseTest.driver, methodname);
//	        test.addScreenCaptureFromPath(path);
//	    } catch (IOException e) {
//	        e.printStackTrace();
//	    }
//	}
		
		public void onTestFailure(ITestResult result) {

		    String methodName = result.getMethod().getMethodName();
		    Throwable throwable = result.getThrowable();

		    test = reports.createTest(methodName);
	    
		    test.log(Status.FAIL, MarkupHelper.createLabel(methodName + " TestScript Failed", ExtentColor.RED));

		    test.log(Status.FAIL, throwable);

		    Reporter.log(methodName + " TestScript Failed: " + throwable, true);

		    try {
		    	
		        String path = wutils.screenshotwebpage1(BaseTest.driver, methodName);
		        test.addScreenCaptureFromPath(path, "Failure Screenshot");
		        
		    } catch (IOException e) {
		      
		    	e.printStackTrace();
		        test.log(Status.FAIL, "Screenshot capture failed: " + e.getMessage());
		        
		    }
		}

		
	public void onTestSkipped(ITestResult Result)					
	{		
		System.out.println("Name of test method skipped:" + Result.getName() );  		

		test = reports.createTest(Result.getName());
		test.log(Status.SKIP, MarkupHelper.createLabel("Name of the skip test case is: " + Result.getName() ,ExtentColor.YELLOW));
		
	}	
	

			
	public void onTestStart(ITestResult Result)					
	{		
		System.out.println("Name of test method started:" + Result.getName() );  		
		
	}	
	
	
			

	public void onTestSuccess(ITestResult Result)					
	{		
		
		System.out.println("Name of test method sucessfully executed:" + Result.getName() );  		
		test = reports.createTest(Result.getName());
		test.log(Status.PASS, MarkupHelper.createLabel("Name of the passed test case is: " + Result.getName() ,ExtentColor.GREEN));
		
	}		


	public void onTestFailedButWithinSuccessPercentage(ITestResult Result)					
	{		

	}

}