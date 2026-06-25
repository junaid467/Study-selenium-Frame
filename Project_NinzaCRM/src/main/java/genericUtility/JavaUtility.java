package genericUtility;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.Set;

import org.openqa.selenium.WebDriver;

public class JavaUtility {

	public int getRandomNumber(int boundvalue)
	{
		Random random = new Random();
		int value = random.nextInt(boundvalue);
		return value;
	}
	
	public String getLocalDateTime()
	{
		return LocalDateTime.now().toString().replace(":", "_");
	}
	
	/**
	 * To switch the driver control
	 * @param driver
	 * @param PartialTitle
	 */
	public void switchToWindow(WebDriver driver, String Title)
	{
		Set<String> allSessionID = driver.getWindowHandles();
		
		 for (String string : allSessionID) {
			 
			String CurrentTitle = driver.switchTo().window(string).getTitle();
			 
			if (CurrentTitle.equals(Title)) {
				 
				break;
				
			}
			 
		 }
		 
	}
	
}
