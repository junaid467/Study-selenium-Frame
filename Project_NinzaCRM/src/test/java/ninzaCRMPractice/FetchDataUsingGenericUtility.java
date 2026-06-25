package ninzaCRMPractice;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import genericUtility.WebDriverUtility;
import genericUtility.commomCode;

public class FetchDataUsingGenericUtility {

	public static void main(String[] args) throws IOException {
	
		commomCode cc = new commomCode();
		
		String URL = cc.getDatafrompropertiesFile("url");
		String UN = cc.getDatafrompropertiesFile("username");
		String PASSWORD = cc.getDatafrompropertiesFile("passowrd");
		
		WebDriver driver = new ChromeDriver();
		
		WebDriverUtility wUtil = new WebDriverUtility();
		
		wUtil.toMaxBrowser(driver);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get(URL);
		driver.findElement(By.id("username")).sendKeys(UN);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[@type='submit']")).submit();

	}

}
