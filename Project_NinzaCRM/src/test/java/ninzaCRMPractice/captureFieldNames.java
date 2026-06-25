package ninzaCRMPractice;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class captureFieldNames {

	public static void main(String[] args) throws IOException {
	
		FileInputStream ip = new FileInputStream("C:\\Eclipse\\Project_NinzaCRM\\src\\test\\resources\\credentials.properties");
		
		Properties prop = new Properties();
		
		prop.load(ip);
		
		String link = prop.getProperty("URL");
		String cred = prop.getProperty("Password");
		String name = prop.getProperty("Name");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(link);
		
		driver.findElement(By.id("username")).sendKeys(name);
		driver.findElement(By.id("inputPassword")).sendKeys(cred);
		driver.findElement(By.xpath("//button[@type='submit']")).submit();
		
		
		

	}

}
