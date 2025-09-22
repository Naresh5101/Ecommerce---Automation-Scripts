package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SignupLoginPage {

	WebDriver driver;

	@FindBy(xpath = "//div[@class='signup-form']//h2")
	WebElement newUserSignupText;

	@FindBy(xpath = "//input[@name='name']")
	WebElement nameField;

	@FindBy(xpath = "//input[@data-qa='signup-email']")
	WebElement emailField;

	@FindBy(xpath = "//button[text()='Signup']")
	WebElement signupBtn;

	@FindBy(xpath = "//p[contains(text(),'Email Address already exist!')]")
	WebElement EmailalreadyexistLoc;

	public SignupLoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public boolean isNewUserSignupVisible() {
		return newUserSignupText.isDisplayed();
	}

	public void enterNameEmail(String name, String email) {
		nameField.sendKeys(name);
		emailField.sendKeys(email);
	}

	public void clickSignup() {
		signupBtn.click();

	}
	
	public boolean Emailalreadyexist() {
		return EmailalreadyexistLoc.isDisplayed();
	}

}
