package generic_utilities;

import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListenerImplementation implements ITestListener,ISuiteListener{
			
		ExtentReports report;
		ExtentTest test;
		
		@Override
		public void onStart(ISuite suite) {
			String date=new Date().toString().replaceAll(" ","_").replaceAll(":","-");
			ExtentSparkReporter spark=new ExtentSparkReporter("./AdvanceReport/report"+date+".html");
			spark.config().setDocumentTitle("crm vtiger Extent Report");
			spark.config().setReportName("Report");
			spark.config().setTheme(Theme.DARK);
			
			report=new ExtentReports();
			report.attachReporter(spark);
			report.setSystemInfo("OS","Windows11" );
		}

		@Override
		public void onFinish(ISuite suite) {
			System.out.println("====Suite Excecution Finished====");
			report.flush();
		}

		@Override
		public void onTestStart(ITestResult result) {
			System.out.println(result.getMethod().getMethodName()+"====Excecution Started====");
			test=report.createTest(result.getMethod().getMethodName());
			UtilityClassObject.setTest(test);
			UtilityClassObject.getTest().log(Status.INFO, "===Excecution Started===");
			
			
		}

		@Override
		public void onTestSuccess(ITestResult result) {
			System.out.println(result.getMethod().getMethodName()+"====Execution Successful====");
			UtilityClassObject.getTest().log(Status.PASS, "===Execution Successful===");
			
		}

		@Override
		public void onTestFailure(ITestResult result) {
			System.out.println(result.getMethod().getMethodName()+"====Execution Failed====");
			UtilityClassObject.getTest().log(Status.FAIL, "====Execution Failed====");
			TakesScreenshot ts=(TakesScreenshot)UtilityClassObject.getDriver();
			String src=ts.getScreenshotAs(OutputType.BASE64);
			
			UtilityClassObject.getTest().addScreenCaptureFromBase64String(src, result.getMethod().getMethodName());
			UtilityClassObject.getTest().log(Status.FAIL, result.getThrowable());
			
		}

		@Override
		public void onTestSkipped(ITestResult result) {
			System.out.println(result.getMethod().getMethodName()+"====Execution Skipped====");
			UtilityClassObject.getTest().log(Status.SKIP, "====Execution Skipped====");
		}

		
	}


