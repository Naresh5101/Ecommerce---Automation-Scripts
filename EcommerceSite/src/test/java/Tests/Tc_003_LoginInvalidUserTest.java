package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.LoginPage;
import Pages.LoginPageInvalidCredentialPage;
import Pages.homePage;

public class Tc_003_LoginInvalidUserTest extends BaseTest{
	
	
	@Test
	public void loginUserTest() {
		homePage home = new homePage(driver);
		LoginPage Login=new LoginPage(driver);
		LoginPageInvalidCredentialPage invalid=new LoginPageInvalidCredentialPage(driver);
		driver.get("https://automationexercise.com/");

		Assert.assertTrue(home.isHomePageLogoVisible(),"Home page not visible");
		home.clickSignupLogin();
		
		Assert.assertTrue(Login.isLoginYourAccCont(),"Login content not available");           
		
		Login.enterEmailandPass("naniinvalid@yopmail.com", "Tester1*");
		Login.ClickLoginBtn();
		
		Assert.assertTrue(invalid.isLoginErrorVisible(),"Error message is not visible");
		
		Assert.assertEquals(
				invalid.getLoginErrorText(),
			    "Your email or password is incorrect!",
			    "Error message text is incorrect"
			);
	}

}
