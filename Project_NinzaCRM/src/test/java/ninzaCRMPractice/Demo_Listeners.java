package ninzaCRMPractice;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class Demo_Listeners implements ITestListener{

	@Override
	public void onTestSuccess(ITestResult result) {
	
		Reporter.log("Testcase pass", true);
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
		Reporter.log("Testcase fail", true);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		
		Reporter.log("Testcase skipped", true);
	}

	
}
