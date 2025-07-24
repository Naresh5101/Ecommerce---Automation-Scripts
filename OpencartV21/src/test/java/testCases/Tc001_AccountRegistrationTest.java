package testCases;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;

public class Tc001_AccountRegistrationTest extends BaseClass {
	
	
	
	
	
	@Test
	public void verify_Account_Registration() throws InterruptedException {
		
		HomePage hp=new HomePage(driver);
		//Thread.sleep(5000);

		hp.ClickMyAccount();
		//Thread.sleep(3000);
		hp.ClickRegister();
		//Thread.sleep(3000);

		
		
		AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
		regpage.setFirstName(randomString());
		regpage.setLastName(randomString());
		regpage.setEmail(randomString()+"@gmail.com");
		regpage.setTelephone(randomNumeric());
		regpage.setPassword("Tester1*");
		regpage.setConfirmPassword("Tester1*");
		regpage.setPrivacyPolicy();
		Thread.sleep(5000);
		regpage.clickContinue();
		
		String confmsg=regpage.getConfirmationMsg();
		Assert.assertEquals(confmsg, "Your Account Has Been Created!");
	}
	
	public String randomString() {
		String generatedstring= RandomStringUtils.randomAlphabetic(4);
		return generatedstring;
	}
	
	public String randomNumeric() {
		String generatednumeric= RandomStringUtils.randomNumeric(8);
		return generatednumeric;
	}
	
	public String randomAlphaNumeric() {
		String generatedstring= RandomStringUtils.randomNumeric(4);
		String generatednumeric= RandomStringUtils.randomNumeric(8);

		return (generatedstring+"@"+generatednumeric);
	}

}
