package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
@FindBy (id = "username")
private WebElement name;

@FindBy (id = "inputpassword")
private WebElement PasswordTextField;

@FindBy (xpath = "//button[@type='submit']")
private WebElement LoginButton;

@FindBy (xpath = "//a[text()='Forgot password?']" )
private WebElement ForgotPasswordLink;

@FindBy (xpath = "//a[text()='Create Account']")
private WebElement CreateAccountLink;



public LoginPage(WebDriver driver)
{
	PageFactory.initElements(driver, this);
	
}
 // Right click --> Source --> Select getters --> generate getters
public WebElement getName() {
	return name;
}

public WebElement getPasswordTextField() {
	return PasswordTextField;
}

public WebElement getLoginButton() {
	return LoginButton;
}

public WebElement getForgotPasswordLink() {
	return ForgotPasswordLink;
}

public WebElement getCreateAccountLink() {
	return CreateAccountLink;
}

}