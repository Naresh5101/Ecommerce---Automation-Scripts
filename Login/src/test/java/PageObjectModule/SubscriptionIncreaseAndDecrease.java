package PageObjectModule;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SubscriptionIncreaseAndDecrease {
	WebDriver driver;

	// Initialize constructor
	SubscriptionIncreaseAndDecrease(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	// Locators for Upgrade
	@FindBy(xpath = "//label[normalize-space()='Billing & Subscriptions']")
	WebElement BillingSubLoc;

	@FindBy(xpath = "//button[normalize-space()='Upgrade/Downgrade']")
	WebElement UpgradeDowngradeLoc;

	@FindBy(xpath = "//input[@name='subscription-count']")
	WebElement TxtSubCountLoc;

	@FindBy(xpath = "//button[contains(text(),'Upgrade →')]")
	WebElement upgradeButtonLoc;
	
	

	// Locators for Down grade
	@FindBy(xpath = "//button[normalize-space()='Upgrade/Downgrade']")
	WebElement DowngradeLoc;

	@FindBy(xpath = "//input[@name='subscription-count']")
	WebElement DownGradeSubCountLoc;

	@FindBy(xpath = "//button[contains(text(),'Downgrade →')]")
	WebElement DowngradeButtonLoc;

	// Action methods for Upgrade
	public void BillingAndSubscriptionTab() {
		BillingSubLoc.click();
	}

	public void UpgradeDowngradeButton() {
		UpgradeDowngradeLoc.click();

	}

	public void IncreaseDecreaseTxtBox(String UpgradeCount) {
		TxtSubCountLoc.clear();
		TxtSubCountLoc.sendKeys(UpgradeCount);

	}

	public void UpgradeButtonClick() {
		upgradeButtonLoc.click();
	}

	
	
	// Action methods for Down Grade
	public void Downgrade() {
		DowngradeLoc.click();
	}

	public void subCountdown(String DowngradeCount) {
		DownGradeSubCountLoc.clear();
		DownGradeSubCountLoc.sendKeys(DowngradeCount);
	}
	
	public void DowngradeButton() {
		DowngradeButtonLoc.click();
	}
}
