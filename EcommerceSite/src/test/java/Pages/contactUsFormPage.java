package Pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class contactUsFormPage {

	WebDriver driver;

	@FindBy(xpath = "//a[contains(text(),'Contact us')]")
	WebElement ContactUsLoc;

	@FindBy(xpath = "//h2[text()='Get In Touch']")
	WebElement getinTouchLoc;

	@FindBy(xpath = "//input[@data-qa=\"name\"]")
	WebElement nameLoc;
	@FindBy(name = "email")
	WebElement emailLoc;
	@FindBy(name = "subject")
	WebElement subjectLoc;
	@FindBy(id = "message")
	WebElement messageLoc;
	@FindBy(name = "upload_file")
	WebElement uploadFileLoc;
	@FindBy(xpath = "//input[@name='submit']")
	WebElement submitBtnLoc;
	@FindBy(xpath = "//div[text()='Success! Your details have been submitted successfully.' and @class='status alert alert-success']")
	WebElement sucessMsgLoc;

	@FindBy(xpath = "//a[contains(text(),'Home')]")
	WebElement HomeBtnLoc;

	public contactUsFormPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void contactusBtn() {
		ContactUsLoc.click();
	}

	public boolean isgetinTouchVisible() {
		return getinTouchLoc.isDisplayed();
	}

	public void enterName(String name) {
		nameLoc.sendKeys(name);
	}

	public void enterEmail(String email) {
		emailLoc.sendKeys(email);
	}

	public void enterSubject(String subject) {
		subjectLoc.sendKeys(subject);
	}

	public void enterMessage(String message) {
		messageLoc.sendKeys(message);
	}

	public void uploadFile(String UploadFile) {
		uploadFileLoc.sendKeys(UploadFile);
	}

	public void submitBtnClick() {
		submitBtnLoc.click();
	}

	public void clickOkBtn() {
		Alert alert = driver.switchTo().alert();
		alert.accept();
	}

	public boolean isSucessmessageVisible() {
		return sucessMsgLoc.isDisplayed();

	}
	
	public void homeBtnClick() {
		HomeBtnLoc.click();
	}
}
