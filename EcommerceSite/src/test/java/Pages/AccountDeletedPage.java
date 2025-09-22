package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountDeletedPage {
	 WebDriver driver;

	    @FindBy(xpath = "//a[contains(text(),'Delete Account')]")
	    WebElement deleteAccountBtn;

	    @FindBy(xpath = "//b[text()='Account Deleted!']")
	    WebElement accountDeletedText;

	    @FindBy(xpath = "//a[text()='Continue']")
	    WebElement continueBtn;

	    public AccountDeletedPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    public void clickDeleteAccount() {
	        deleteAccountBtn.click();
	    }

	    public boolean isAccountDeletedVisible() {
	        return accountDeletedText.isDisplayed();
	    }

	    public void clickContinue() {
	        continueBtn.click();
	    }

}
