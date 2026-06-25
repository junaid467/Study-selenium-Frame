package listenersUtility;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class ListenersImplementationClass implements ITestListener,ISuiteListener{

	@Override
	public void onStart(ISuite suite) {
		
		Reporter.log("Report config", true);
	}

	@Override
	public void onFinish(ISuite suite) {
		
		Reporter.log("Report backup", true);
	}

	@Override
	public void onTestStart(ITestResult result) {
		
		Reporter.log("Test case pass", true);
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
		Reporter.log("Test case fail", true);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		
		Reporter.log("Test case skipped", true);
	}
	
	
	
	

}
