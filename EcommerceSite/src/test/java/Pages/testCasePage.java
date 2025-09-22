package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class testCasePage {
	WebDriver driver;

	@FindBy(xpath = "//a[@href='/test_cases']")
	WebElement testcaseLoc;
	
	@FindBy(xpath="//h2//b[contains(text(),'Test Cases')]")
	WebElement testcaseNavLoc;
	

	public testCasePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
		
		public void testCaseBtnClick() {
			testcaseLoc.click();
		}
		
		public boolean testcaseContent() {
			return testcaseNavLoc.isDisplayed();
		}

	}


