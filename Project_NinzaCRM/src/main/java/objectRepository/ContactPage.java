package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactPage {

	@FindBy(name =  "organizationName")
	private WebElement OrganizationNameTextField;
	
	@FindBy(name =  "title")
	private WebElement TitleTextField;
	
	@FindBy(name =  "contactName")
	private WebElement ContactNameTextField;
	
	@FindBy(name =  "mobile")
	private WebElement MobileTextField;
	
	@FindBy(xpath = "//*[name()='svg' and @data-icon='plus']")
	private WebElement SelectCampaginSVG;
	

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement CreateContactButton;
	
	public ContactPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		
	}

	public WebElement getOrganizationNameTextField() {
		return OrganizationNameTextField;
	}

	public WebElement getTitleTextField() {
		return TitleTextField;
	}

	public WebElement getContactNameTextField() {
		return ContactNameTextField;
	}

	public WebElement getMobileTextField() {
		return MobileTextField;
	}
	
	public WebElement getSelectCampaginSVG() {
		return SelectCampaginSVG;
	}

	public WebElement getCreateContactButton() {
		return CreateContactButton;
	}
	
}
