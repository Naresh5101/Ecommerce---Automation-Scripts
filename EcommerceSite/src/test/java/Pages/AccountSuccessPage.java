package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountSuccessPage {
	WebDriver driver;
	 @FindBy(xpath = "//b[text()='Account Created!']")
	    WebElement accountCreatedText;

	    @FindBy(xpath = "//a[text()='Continue']")
	    WebElement continueBtn;

	    @FindBy(xpath = "//li//a[contains(text(),'Logged in as')]")
	    WebElement loggedInAs;

	    public AccountSuccessPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    public boolean isAccountCreatedVisible() {
	        return accountCreatedText.isDisplayed();
	    }

	    public void clickContinue() {
	        continueBtn.click();
	    }

	    public boolean isLoggedInAsVisible() {
	        return loggedInAs.isDisplayed();
	    }
	
	
	
	

}
