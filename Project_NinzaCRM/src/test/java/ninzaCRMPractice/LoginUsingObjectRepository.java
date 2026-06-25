package ninzaCRMPractice;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import genericUtility.WebDriverUtility;
import genericUtility.commomCode;
import objectRepository.LoginPage;

public class LoginUsingObjectRepository {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		WebDriverUtility wUtil = new WebDriverUtility();
		commomCode cc = new commomCode();
		
		String URL = cc.getDatafrompropertiesFile("url");
		String UN = cc.getDatafrompropertiesFile("username");
		String PASSWORD = cc.getDatafrompropertiesFile("passowrd");
		
		WebDriver driver = new ChromeDriver();
		
		wUtil.toMaxBrowser(driver);
		wUtil.implicitwait(driver, 15);
		
		driver.get(URL);
		
		LoginPage login = new LoginPage(driver);
		
		login.getName().sendKeys(UN);
		login.getPasswordTextField().sendKeys(PASSWORD);
		login.getLoginButton().click();
	}

}
