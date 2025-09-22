package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	WebDriver driver;

	@FindBy(xpath = "//h2[contains(text(),'Login to your account')]")
	WebElement LoginYourAccContLoc;

	@FindBy(xpath = "//input[@data-qa='login-email']")
	WebElement loginEmailBtnLoc;

	@FindBy(xpath = "//input[@data-qa='login-password']")
	WebElement logininPassBtnLoc;

	@FindBy(xpath = "//button[@data-qa='login-button']")
	WebElement loginBtnLoc;

	@FindBy(xpath = "//a[contains(text(),'Logged in as')]")
	WebElement nameLoc;

	@FindBy(xpath = "//a[contains(text(),'Logout')]")
	WebElement logoutBtnLoc;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public boolean isLoginYourAccCont() {
		return LoginYourAccContLoc.isDisplayed();

	}

	public void enterEmailandPass(String email, String Pass) {
		loginEmailBtnLoc.sendKeys(email);
		logininPassBtnLoc.sendKeys(Pass);

	}

	public void ClickLoginBtn() {
		loginBtnLoc.click();
	}

	public boolean isUserName() {
		return nameLoc.isDisplayed();
	}
	
	public void logoutBtn() {
		logoutBtnLoc.click();
		
	}

}
