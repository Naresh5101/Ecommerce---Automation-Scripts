package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class homePage {
	WebDriver driver;

	@FindBy(xpath = "//a[@href='/login']")
	WebElement signupLoginBtn;

	@FindBy(xpath = "//img[@src='/static/images/home/logo.png']")
	WebElement homeLogo;

	public homePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public boolean isHomePageVisible() {
		return driver.getTitle().contains("Automation Exercise");
	}

	public void clickSignupLogin() {
		signupLoginBtn.click();
	}
	
	public boolean isHomePageLogoVisible() {
		return homeLogo.isDisplayed();
		
	}

}
