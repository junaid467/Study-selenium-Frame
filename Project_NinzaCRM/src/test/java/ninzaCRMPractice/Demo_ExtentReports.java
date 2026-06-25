package ninzaCRMPractice;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import genericUtility.BaseClass;

public class Demo_ExtentReports extends BaseClass {

	@Test
	private void reports() {
		// TODO Auto-generated method stub

		ExtentSparkReporter spark = new ExtentSparkReporter("./reports/extentreports.html");
		
		ExtentReports extentReport = new ExtentReports();
		
		extentReport.attachReporter(spark);
		
		ExtentTest ExtentTest = extentReport.createTest("report");
		
		ExtentTest.log(Status.PASS, "Test case pass");
		
		//copy and paste any program, then run to see reports
		
		extentReport.flush();
		
		
		
		
		
	}
	
}
