package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.LoginPage;
import Pages.SignupLoginPage;
import Pages.homePage;

public class TC_005_RegisterUserExistingEmailTest extends BaseTest {
	
	@Test
	public void ExistingUser() {
		homePage home = new homePage(driver);
		SignupLoginPage signupLogin = new SignupLoginPage(driver);
	
		driver.get("https://automationexercise.com/");
		Assert.assertTrue(home.isHomePageLogoVisible(),"Home page not visible");
		home.clickSignupLogin();
		
		signupLogin.isNewUserSignupVisible();
		signupLogin.enterNameEmail("Nanie", "naniz2@yopmail.com");
		signupLogin.clickSignup();

		Assert.assertTrue(signupLogin.Emailalreadyexist(),"Email Address already exist! not displayed");
		
		
	}
	

}
