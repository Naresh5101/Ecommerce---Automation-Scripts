package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
	WebDriver driver;

	// Constructor
	public HomePage(WebDriver driver) {
		super(driver);
	}

	// locating elements

	@FindBy(xpath = "//span[text()='My Account']")
	WebElement LnkMyAccount;
	@FindBy(xpath = "//a[text()='Register']")
	WebElement LnkRegister;

	public void ClickMyAccount() {
		LnkMyAccount.click();

	}
	
	public void ClickRegister() {
		LnkRegister.click();

	}

}
