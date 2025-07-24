package PageObjectModule;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
	WebDriver driver;
	
	//Constructor
	 LoginPage(WebDriver driver) {
		this.driver=driver;

	 }
	
	//Locators
By txt_email_Loc=By.xpath("//input[@id='email-address']");
By txt_password_Loc=By.xpath("//input[@id='password']");
By checkbox_Loc=By.xpath("//input[@name='agreement']");
By Btn_proceed_Loc=By.xpath("//button[normalize-space()='Proceed']//*[name()='svg']");
By ScrollPageLoc=By.xpath("//input[@name='agreement']");
	 
	 
	
	//Action method
public void setEmail(String emailpass) {
	driver.findElement(txt_email_Loc).sendKeys(emailpass);
}

public void setPassword(String PwdPass) {
	driver.findElement(txt_password_Loc).sendKeys(PwdPass);
	
}

public void checkboxClick() throws InterruptedException {
	driver.findElement(checkbox_Loc).click();
	Thread.sleep(3000);
	
}

public void scrollPage() {
	WebElement scroll =driver.findElement(ScrollPageLoc);
	JavascriptExecutor js= (JavascriptExecutor) driver;
	js.executeScript("arguments[0].scrollIntoView(true);", scroll);
}

public void proceedClick() {
	driver.findElement(Btn_proceed_Loc).click();
	
}
	
	
	//

}
