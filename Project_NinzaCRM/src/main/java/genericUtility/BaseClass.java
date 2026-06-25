package genericUtility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import objectRepository.LoginPage;

public class BaseClass {

	public WebDriverUtility wUtil = new WebDriverUtility();
	public commomCode fUtil = new commomCode();
	public WebDriver driver;
	

		
	@BeforeClass
	public void beforeClass() throws IOException {

	//launch browser
//	WebDriver driver = new ChromeDriver();
		
	String BROWSER = fUtil.getDataFromPropertiesFile("browser");
	
	if (BROWSER.equals("chrome")) {
		
		driver = new ChromeDriver();
		
	} else if (BROWSER.equals("edge")) {
		
		driver = new EdgeDriver();
		
	} else if (BROWSER.equals("firefox")) {
		
		driver = new FirefoxDriver();
	
	} else if (BROWSER.equals("safari")) {
		
		driver = new SafariDriver();
	
	}
	
	//maximize browser
	wUtil.toMaxBrowser(driver);
	
	//implicit wait
	wUtil.implicitwait(driver, 10);
	
	System.out.println("BeforeClass Executed - launching browser done");
	
	}
	
	
	@BeforeMethod
	public void beforeMethod() throws IOException, InterruptedException {
	
	//Login Data
	String URL = fUtil.getDataFromPropertiesFile("url");
	String USERNAME = fUtil.getDataFromPropertiesFile("username");
	String PASSWORD = fUtil.getDataFromPropertiesFile("password");
	
	//navigate to application
	driver.get(URL);
	
	//login
	LoginPage loginPage = new LoginPage(driver);
	
	loginPage.getName().sendKeys(USERNAME);
	loginPage.getPasswordTextField().sendKeys(PASSWORD);
	loginPage.getLoginButton().click();

	Thread.sleep(5000);

	System.out.println("BeforeMethod Executed - login done");
	
	}
	
	@AfterMethod
	private void afterMethod() {
	
		//Logout
		HomePage homepage = new HomePage(driver);
		
		wUtil.toMouseHoverByWebElement(driver, homepage.getUserIConSVG());
			
		homepage.getLogoutLink().click();
		
		System.out.println("AfterClass Executed - logout done");
		
	}	
			
	@AfterClass
	private void afterClass() {
		
		//close browser
		
		driver.quit();
		
		System.out.println("AfterClass Executed - closing browser done");
		
	}
	
	@BeforeTest
	public void beforeTest() {

		System.out.println("Pre-Condition Executed");
		
		
	}
	
	@AfterTest
	public void afterTest() {

		System.out.println("Post-Condition Executed");
		
	}
	
	@BeforeSuite
	public void beforeSuite() {

		System.out.println("Database Connection Established");
		
	}

	@AfterSuite
	public void afterSuite() {

		System.out.println("Database Connection Terminated");
		
	}
}
