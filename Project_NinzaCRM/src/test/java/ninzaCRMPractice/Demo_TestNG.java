package ninzaCRMPractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo_TestNG {
	
	// if priority is not given it will execute in ASCII order of Method name (Capital alphabets first followed by small alphabets)
    // In the case if priority is not given, the order of execution will be 
	// SearchProduct --> Verify --> launchBrower --> login --> navigateToApp
	//default value of priority is 0
	//negative values can also be given for priority
	
	
	//invocation count --> number of times test case to be executed
	//for invocation count default value is 0
	//for invocation count negative value is not allowed
	
	//thread pool size should be equal or less than invocation count
	//thread pool size does execution parallel
	
	//enabled=false --> that test case will be skipped
	
    @Test(priority = 1, invocationCount = 2, threadPoolSize = 2)
	public void launchBrowser() throws InterruptedException {
		
    	
    	//Reporter.log --> true [ prints in both console and report]
    	//Reporter.log --> false [ prints only in console]
		Reporter.log("launch Browser", true); //SOP
		
		WebDriver driver = new ChromeDriver();
		Thread.sleep(3000);
		driver.quit();
	}
	@Test(priority = 2, enabled = false)
	public void navigateToApp() {
		
		Reporter.log("navigated to App", true);
	}
	
	@Test(priority = 5)
	public void Verify() {
		
		Reporter.log("Verify successful",true);
		Reporter.log("Demo executed",true);
	}
	@Test(priority = 3)
	public void login() {
		
		Reporter.log("login successful",true);

	}
	@Test(priority = 4)
	public void SearchProduct() {
		
		Reporter.log("SearchProduct successful",true);

		
	}
	
	
	
}
