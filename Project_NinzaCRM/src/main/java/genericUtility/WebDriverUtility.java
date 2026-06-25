package genericUtility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class WebDriverUtility {
	
	public void toMaxBrowser(WebDriver driver)
	{
		driver.manage().window().maximize();
	}
	
	public void implicitwait(WebDriver driver, int secs)
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(secs));
	}
	
	public void toClick(WebDriver driver)
	{
		Actions act = new Actions(driver);
		act.click().perform();
		
	}
	
	public void toClickWebElement(WebDriver driver, WebElement WebElementTarget)
	{
		Actions act = new Actions(driver);
		act.click(WebElementTarget).perform();
	}

	public void clickAndHold(WebDriver driver)
	{
		Actions act = new Actions(driver);
		act.clickAndHold().perform();
	}

	public void doubleClick(WebDriver driver)
	{
		Actions act = new Actions(driver);
		act.doubleClick().perform();
	}
	
	public void toDoubleClickWebElement(WebDriver driver, WebElement WebElementTarget)
	{
		Actions act = new Actions(driver);
		act.doubleClick(WebElementTarget).perform();
	}
	
	public void toMouseHoverByWebElement(WebDriver driver, WebElement WebElementTarget)
	{
		Actions act = new Actions(driver);
		act.moveToElement(WebElementTarget).perform();
	}
	
	public void toMouseHoverByWebCordinates(WebDriver driver, int X, int Y)
	{
		Actions act = new Actions(driver);
		act.moveByOffset(X, Y).perform();
	}
	
	public void selectByIndex(WebElement element, int num)
	{
		Select sc = new Select(element);
		sc.selectByIndex(num);
	}
	
	public void selectByValue(WebElement element, String value)
	{
		Select sc = new Select(element);
		sc.selectByValue(value);
	}
	
	public void selectByVisibleText(WebElement element, String visibleText)
	{
		Select sc = new Select(element);
		sc.selectByVisibleText(visibleText);
	}
	
	public void switchToFrameByIndex(WebDriver driver, int index)
	
	{
		driver.switchTo().frame(index);
	}
	
    public void switchToFrameByNameOrId(WebDriver driver, String NameOrId)
	
	{
		driver.switchTo().frame(NameOrId);
	}
	
    public void switchToFrameElement(WebDriver driver, WebElement frameElement)

    {
	     driver.switchTo().frame(frameElement);
    }

     public void switchToParentFrame(WebDriver driver)

     {
	      driver.switchTo().parentFrame();
     }

    public void switchToSDefaultContent(WebDriver driver)

    {
    	driver.switchTo().defaultContent();
    }
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
