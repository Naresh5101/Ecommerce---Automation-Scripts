package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class AccountCreationPage {
	WebDriver driver;

	@FindBy(xpath = "//h2//b[contains(text(),'Enter Account Information')]")
	WebElement accountInfoText;

	@FindBy(xpath = "//input[@id='id_gender1']")
	WebElement titleMr;

	@FindBy(id = "password")
	WebElement passwordField;

	@FindBy(id = "days")
	WebElement daysDropdown;

	@FindBy(id = "months")
	WebElement monthsDropdown;

	@FindBy(id = "years")
	WebElement yearsDropdown;

	@FindBy(id = "newsletter")
	WebElement newsletterCheckbox;

	@FindBy(id = "optin")
	WebElement offersCheckbox;

	@FindBy(id = "first_name")
	WebElement firstNameField;

	@FindBy(id = "last_name")
	WebElement lastNameField;

	@FindBy(id = "company")
	WebElement companyField;

	@FindBy(id = "address1")
	WebElement address1Field;

	@FindBy(id = "address2")
	WebElement address2Field;

	@FindBy(id = "country")
	WebElement countryDropdown;

	@FindBy(id = "state")
	WebElement stateField;

	@FindBy(id = "city")
	WebElement cityField;

	@FindBy(id = "zipcode")
	WebElement zipcodeField;

	@FindBy(id = "mobile_number")
	WebElement mobileNumberField;

	@FindBy(xpath = "//button[text()='Create Account']")
	WebElement createAccountBtn;

	public AccountCreationPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public boolean isAccountInfoVisible() {
		return accountInfoText.isDisplayed();
	}

	public void fillBasicDetails(String password, String day, String Month, String year) {
		titleMr.click();
		passwordField.sendKeys(password);
		new Select(daysDropdown).selectByValue(day);
		new Select(monthsDropdown).selectByValue(Month);
		new Select(yearsDropdown).selectByValue(year);
	}

	public void selectCheckboxes() {
		newsletterCheckbox.click();
		offersCheckbox.click();
	}

	public void fillAddressDetails(String fname, String lname, String company, String address1, String address2,
			String country, String state, String city, String zip, String mobile) {
		firstNameField.sendKeys(fname);
		lastNameField.sendKeys(lname);
		companyField.sendKeys(company);
		address1Field.sendKeys(address1);
		address2Field.sendKeys(address2);
		new Select(countryDropdown).selectByVisibleText(country);
		stateField.sendKeys(state);
		cityField.sendKeys(city);
		zipcodeField.sendKeys(zip);
		mobileNumberField.sendKeys(mobile);
	}

	public void clickCreateAccount() {
		createAccountBtn.click();
	}

}
