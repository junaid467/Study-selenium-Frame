package ninzaCRMPractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo_GroupExecution_Test {

	@Test(priority = 1, groups = "smoke")
	public void launchBrowser() throws InterruptedException {
		
		Reporter.log("launch Browser", true); //SOP
		
		WebDriver driver = new ChromeDriver();
		Thread.sleep(3000);
		driver.quit();
	}
	@Test(priority = 2, groups = "smoke")
	public void navigateToApp() {
		
		Reporter.log("navigated to App", true);
	}
	
	@Test(priority = 5, groups = "regression")
	public void Verify() {
		
		Reporter.log("Verify successful",true);
		Reporter.log("Demo2 executed",true);
	}
	@Test(priority = 3, groups = "regression")
	public void login() {
		
		Reporter.log("login successful",true);

	}
	@Test(priority = 4, groups = "regression")
	public void SearchProduct() {
		
		Reporter.log("SearchProduct successful",true);
	
}
	
}
