package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.AccountCreationPage;
import Pages.AccountDeletedPage;
import Pages.AccountSuccessPage;
import Pages.SignupLoginPage;
import Pages.homePage;

public class TC_001_RegisterUserTest extends BaseTest {

	@Test
	public void registerUserTest() throws InterruptedException {
		homePage home = new homePage(driver);
		SignupLoginPage signupLogin = new SignupLoginPage(driver);
		AccountCreationPage accountCreation = new AccountCreationPage(driver);
	    AccountSuccessPage accountSuccess = new AccountSuccessPage(driver);
        AccountDeletedPage accountDeleted = new AccountDeletedPage(driver);


		driver.get("https://automationexercise.com/");
		Assert.assertTrue(home.isHomePageVisible(), "Home page not visible");

		home.clickSignupLogin();
		Thread.sleep(3000);
		Assert.assertTrue(signupLogin.isNewUserSignupVisible(), "Signup page not visible");

		signupLogin.enterNameEmail("Nani", "nani11@yopmail.com");
		signupLogin.clickSignup();

		Assert.assertTrue(accountCreation.isAccountInfoVisible(), "Account info page not visible");
		accountCreation.fillBasicDetails("Tester1*", "6", "7", "1998");

		accountCreation.selectCheckboxes();

		accountCreation.fillAddressDetails("Naresh", "Tester", "Mistercomp", "balaji nagar 2nd street",
				"Valasaravakkam", "India", "TamilNadu", "Chennai", "600087", "8489210056");
		
		accountCreation.clickCreateAccount();
		
		Assert.assertTrue(accountSuccess.isAccountCreatedVisible(),"Account creation failed");
		accountSuccess.clickContinue();
        Assert.assertTrue(accountSuccess.isLoggedInAsVisible(), "User not logged in");
        
        //accountDeleted.clickDeleteAccount();
        Assert.assertTrue(accountDeleted.isAccountDeletedVisible(), "Account deletion failed");
        accountDeleted.clickContinue();

        
        
		
		

	}

}
