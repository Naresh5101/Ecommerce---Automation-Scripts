package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AcceptCookies {

	private WebDriver driver;

	private By CookieField = By.xpath("//button[text()='Accept All']");// Replace with actual ID
	private By addFirstPat = By
			.xpath("//div[@id='dynamic-tab-component-tabpane-myPatientTab']//button[text()='Add your first patient']");
	private By Addpat = By
			.xpath("//div[@id='dynamic-tab-component-tabpane-myPatientTab']//button[text()='Add New Patient']");

	public AcceptCookies(WebDriver driver) {
		this.driver = driver;
	}

	public Void accept() {

		WebElement Acceptcookies = driver.findElement(CookieField);
		Acceptcookies.click();
		return null;
		// Thread.sleep(5000);
	}

	// Thread.sleep(9000);

	public Void ClickaddFirstPatient() {
		WebElement AddfirstPatient = driver.findElement(addFirstPat);
		AddfirstPatient.click();
		return null;

	}

	public Void addPatient() {
		WebElement AddPatient = driver.findElement(Addpat);
		AddPatient.click();
		return null;
	}

}
