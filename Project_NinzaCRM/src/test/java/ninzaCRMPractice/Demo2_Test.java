package ninzaCRMPractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo2_Test {

	@Test(priority = 1, invocationCount = 2, threadPoolSize = 2)
	public void launchBrowser() throws InterruptedException {
		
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
}
