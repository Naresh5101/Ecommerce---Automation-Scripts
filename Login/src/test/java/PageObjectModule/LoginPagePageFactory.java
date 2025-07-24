package PageObjectModule;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPagePageFactory {
	WebDriver driver;
	
	//Constructor
	LoginPagePageFactory(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);

	 }
	
	//Locators
/*By txt_email_Loc=By.xpath("//input[@id='email-address']");
By txt_password_Loc=By.xpath("//input[@id='password']");
By checkbox_Loc=By.xpath("//input[@name='agreement']");
By Btn_proceed_Loc=By.xpath("//button[normalize-space()='Proceed']//*[name()='svg']");
By ScrollPageLoc=By.xpath("//input[@name='agreement']");
	 */
	
	@FindBy (xpath = "//input[@id='email-address']") WebElement txt_email;
	@FindBy(xpath = "//input[@id='password']") WebElement txt_Pwd;
	@FindBy (xpath = "//input[@name='agreement']") WebElement Checkboxloc;
	@FindBy (xpath="//button[normalize-space()='Proceed']//*[name()='svg']") WebElement ButtonProceed;
	@FindBy (xpath="//input[@name='agreement']") WebElement Scroll;
	 
	
	//Action method
public void setEmail(String emailpass) {
	txt_email.sendKeys(emailpass);
}

public void setPassword(String PwdPass) {
 txt_Pwd.sendKeys(PwdPass);
	
}

public void checkboxClick() throws InterruptedException {
	Checkboxloc.click();
	Thread.sleep(3000);
	
}

public void scrollPage() {
	WebElement scroll =(Scroll);
	JavascriptExecutor js= (JavascriptExecutor) driver;
	js.executeScript("arguments[0].scrollIntoView(true);", scroll);
}

public void proceedClick() {
	ButtonProceed.click();
	
}
	
	
	//

}



