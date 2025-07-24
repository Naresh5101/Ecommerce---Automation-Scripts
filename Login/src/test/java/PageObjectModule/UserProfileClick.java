package PageObjectModule;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UserProfileClick {
	WebDriver Driver;
	WebDriverWait wait;

	// Constructor
	UserProfileClick(WebDriver driver) {
		this.Driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}

	// Locators
	@FindBy(xpath = "//button[@aria-label='close']//*[name()='svg']")
	WebElement ClosetheToastMessage;
	@FindBy(xpath = "//div[contains(@class,'header-user-thumb-text')]")
	WebElement WaitforElementClick;
	// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	// WebElement clickableElement =
	// wait.until(ExpectedConditions.elementToBeClickable(By.id("your-element-id")));
	@FindBy(xpath = "//div[contains(@class,'header-user-thumb-text')]")
	WebElement UserProfile;

	@FindBy(xpath = "//a[normalize-space()='Settings']")
	WebElement clickSettingsLoc;

	@FindBy(xpath = "//label[normalize-space()='Add/Remove Patients']")
	WebElement ClickAddRemovePatientsTabLoc;

	@FindBy(xpath = "//button[normalize-space()='Add New Patient']")
	WebElement ClickaddRemoveButtonLoc;

	//Action method

	public void ToastmessageClose() {
		wait.until(ExpectedConditions.elementToBeClickable(ClosetheToastMessage));
		ClosetheToastMessage.click();
	}

	public void UserProfile() {
		wait.until(ExpectedConditions.elementToBeClickable(WaitforElementClick));

		WaitforElementClick.click();
		// UserProfile.click();
	}

	public void clickSettings() {
		clickSettingsLoc.click();
	}

	public void ClickAddRemovePatientsTab() {
		ClickAddRemovePatientsTabLoc.click();
	}

	public void ClickaddRemoveButton() {
		ClickaddRemoveButtonLoc.click();
	}

}
