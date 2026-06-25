package ninzaCRMPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


public class Demo_DataProvider {

	@DataProvider
	private String[][] login() {
	
		String data[][] = {{"CaptainMarvel","CaptainMarvel@123"},
				           {"CaptainAmerica","CaptainAmerica@123"},
				           {"IronMan","IronMan@123"},
				           {"HawkEye","HawkEye@123"}};
		return data;
     }
	
	@Test(dataProvider = "login")
	private void SignTest(String [] args) { //   [] row value increases
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/login");
		
		driver.findElement(By.id("Email")).sendKeys(args[0]);//   [] column value
		driver.findElement(By.id("Password")).sendKeys(args[1]);//   [] column value 
		driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();//   [2] xpath by index
		driver.quit();
	}
}
