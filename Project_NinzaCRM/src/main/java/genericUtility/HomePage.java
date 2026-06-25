package genericUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	@FindBy (xpath = "//a[text()='Campaigns']")
	private WebElement CampaignsLink;
	
	@FindBy (xpath = "//a[text()='Leads']")
	private WebElement Leads;
	
	@FindBy (xpath = "//a[text()='Opportunities']")
	private WebElement Opportunities;
	
	@FindBy (xpath = "//a[text()='Products']")
	private WebElement Products;
	
	@FindBy (xpath = "//a[text()='Quotes']")
	private WebElement Quotes;
	
	@FindBy (xpath = "//a[text()='Purchase Order']")
	private WebElement PurchaseOrder;
	
	@FindBy (xpath = "//a[text()='Contacts']")
	private WebElement Contacts;
	
	@FindBy (xpath = "//a[text()='Sales Order']")
	private WebElement SalesOrder;
	
	@FindBy (xpath = "//a[text()='Invoice']")
	private WebElement Invoice;
	
	@FindBy (xpath = "//li[text()='Admin Console']")
	private WebElement AdminConsole;
	
	@FindBy (xpath = "//*[name()='svg']")
	private WebElement UserIConSVG;
	
	@FindBy (xpath = "//div[@class='dropdown-item logout']")
	private WebElement Logout;
	
	@FindBy (xpath = "//div[@class='Toastify__toast Toastify__toast--success']")
	private WebElement ToastMessage;
	
	public WebElement getLogoutLink()
	{
		return Logout;
		
	}
	
	@FindBy (xpath = "//button[text()='X']")
	private WebElement ToastCloseIcon;
	
	@FindBy (xpath = "//button[@class='btn btn-info']")
	private WebElement CreateButton;
	
	@FindBy (xpath = "//i[@title='Delete']")
	private WebElement DeleteButton;
	
	@FindBy (xpath = "//input[@value='Delete']")
	private WebElement ConfirmDeleteButton;
	
	@FindBy (xpath = "//input[@value='Cancel']")
	private WebElement CancelButton;
	
	public HomePage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}

	public WebElement getCampaignsLink() {
		return CampaignsLink;
	}

	public WebElement getLeads() {
		return Leads;
	}

	public WebElement getOpportunities() {
		return Opportunities;
	}

	public WebElement getProducts() {
		return Products;
	}

	public WebElement getQuotes() {
		return Quotes;
	}

	public WebElement getPurchaseOrder() {
		return PurchaseOrder;
	}

	public WebElement getContacts() {
		return Contacts;
	}

	public WebElement getSalesOrder() {
		return SalesOrder;
	}

	public WebElement getInvoice() {
		return Invoice;
	}

	public WebElement getAdminConsole() {
		return AdminConsole;
	}

	public WebElement getUserIConSVG() {
		return UserIConSVG;
	}

	public WebElement getLogout() {
		return Logout;
	}

	public WebElement getToastCloseIcon() {
		return ToastCloseIcon;
	}

	public WebElement getCreateButton() {
		return CreateButton;
	}

	public WebElement getDeleteButton() {
		return DeleteButton;
	}

	public WebElement getConfirmDeleteButton() {
		return ConfirmDeleteButton;
	}

	public WebElement getCancelButton() {
		return CancelButton;
	}
	
	public WebElement getToastMessage()
	{
		return ToastMessage;
		
	}
	
	
	
}
