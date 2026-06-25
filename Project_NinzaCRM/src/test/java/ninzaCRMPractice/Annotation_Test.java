package ninzaCRMPractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Annotation_Test {

	@Test(priority = 1)
	public void launchBrowser() throws InterruptedException {
		
		Reporter.log("launch Browser", true); //SOP
		
		WebDriver driver = new ChromeDriver();
		Thread.sleep(3000);
		driver.quit();
	}
	@Test(priority = 2)
	public void navigateToApp() {
		
		Reporter.log("navigated to App", true);
	}
	
	@Test(priority = 5)
	public void Verify() {
		
		Reporter.log("Verify successful",true);
		Reporter.log("Demo2 executed",true);
	}
	@Test(priority = 3)
	public void login() {
		
		Reporter.log("login successful",true);

	}
	@Test(priority = 4)
	public void SearchProduct() {
		
		Reporter.log("SearchProduct successful",true);
	
}
	
	@BeforeSuite
	private void beforesuite() {
		// TODO Auto-generated method stub
		Reporter.log("before suite executed",true);
	}
		
	@AfterSuite
	private void aftersuite() {
		// TODO Auto-generated method stub
		Reporter.log("after suite executed",true);
	}
	
	@BeforeTest
	private void beforetest() {
		// TODO Auto-generated method stub
		Reporter.log("before test executed",true);
	}
	
	@AfterTest
	private void aftertest() {
		// TODO Auto-generated method stub
		Reporter.log("after test executed",true);
	}
	
	@BeforeClass
	private void beforeclass() {
		// TODO Auto-generated method stub
		Reporter.log("before class executed",true);
	}
	
	@AfterClass
	private void afterclass() {
		// TODO Auto-generated method stub
		Reporter.log("after class executed",true);
	}
	@BeforeMethod
	private void beforemethod() {
		// TODO Auto-generated method stub
		Reporter.log("before method executed",true);
	}
	
	@AfterMethod
	private void aftermethod() {
		// TODO Auto-generated method stub
		Reporter.log("after method executed",true);
	}
	
	}
	

