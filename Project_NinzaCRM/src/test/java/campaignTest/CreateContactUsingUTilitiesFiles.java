package campaignTest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import genericUtility.HomePage;
import genericUtility.JavaUtility;
import genericUtility.WebDriverUtility;
import genericUtility.commomCode;
import objectRepository.ContactPage;
import objectRepository.LoginPage;

public class CreateContactUsingUTilitiesFiles {

	public static void main(String[] args) throws InterruptedException, EncryptedDocumentException, IOException {
		
		//Object Creation
				WebDriverUtility wUtil = new WebDriverUtility();
				commomCode fUtil = new commomCode();
				JavaUtility jUtil = new JavaUtility();

				//Login Credentials
				String URL = fUtil.getDataFromPropertiesFile("url");
				String USERNAME = fUtil.getDataFromPropertiesFile("username");
				String PASSWORD = fUtil.getDataFromPropertiesFile("password");
				
				//Test Data
				String ORGANIZATION = fUtil.getDatafromexcelFile("testdata",4,2);
				String TITLE = fUtil.getDatafromexcelFile("testdata",4,3);
				String CONTACTNAME = fUtil.getDatafromexcelFile("testdata",4,4);
				String MOBILE = fUtil.getDatafromexcelFile("testdata",4,5);

				//launch browser
				WebDriver driver = new ChromeDriver();
				
				//maximize browser
				wUtil.toMaxBrowser(driver);
				
				//implicit wait
				wUtil.implicitwait(driver, 10);
				
				//navigate to application
				driver.get(URL);

				//login
				LoginPage loginPage = new LoginPage(driver);
				
				loginPage.getName().sendKeys(USERNAME);
				loginPage.getPasswordTextField().sendKeys(PASSWORD);
				loginPage.getLoginButton().click();
				Thread.sleep(3000);
				
				//Create Contact
				HomePage homepage = new HomePage(driver);
				homepage.getContacts().click();
				
				ContactPage contactpage = new ContactPage(driver);
				homepage.getCreateButton().click();
				
				contactpage.getOrganizationNameTextField().sendKeys(ORGANIZATION);
				contactpage.getTitleTextField().sendKeys(TITLE);
				contactpage.getContactNameTextField().sendKeys(CONTACTNAME);
				contactpage.getMobileTextField().sendKeys("9909890981");
				
				contactpage.getSelectCampaginSVG().click();
				
				jUtil.switchToWindow(driver,"Select Campaign");
				
				driver.findElement(By.xpath("//button[@class='select-btn']")).click();
				
				jUtil.switchToWindow(driver, "Ninza CRM");
				
				contactpage.getCreateContactButton().click();
				
				Thread.sleep(1000);
				
				WebElement ToastCloseIcon = homepage.getToastCloseIcon();
				
				wUtil.toMouseHoverByWebElement(driver, ToastCloseIcon);
				
				String ToastMsg = homepage.getToastMessage().getText();
				
				if(ToastMsg.contains("Successfully Added")) {
					
					System.out.println("TESTCASE PASS");
				} else {
					
					System.out.println("TESTCASE FAILED");
				}

				//http://ToastCloseIcon.click();
				
				wUtil.toMouseHoverByWebElement(driver, homepage.getUserIConSVG());
				
				homepage.getLogoutLink().click();
				
				driver.quit();
			}

	}


