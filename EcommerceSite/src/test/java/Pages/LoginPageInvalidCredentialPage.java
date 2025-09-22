package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageInvalidCredentialPage {

	WebDriver driver;
	
	@FindBy(xpath = "//p[text()='Your email or password is incorrect!']")
	WebElement loginErrorMessage;
	
	public LoginPageInvalidCredentialPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}

	public boolean isLoginErrorVisible() {
	    return loginErrorMessage.isDisplayed();
	}

	public String getLoginErrorText() {
	    return loginErrorMessage.getText();
	}
}
