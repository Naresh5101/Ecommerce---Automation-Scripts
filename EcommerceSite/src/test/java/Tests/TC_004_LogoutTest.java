package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.LoginPage;
import Pages.homePage;

public class TC_004_LogoutTest extends BaseTest {

	@Test
	public void LogoutTest() {

		homePage home = new homePage(driver);
		
		LoginPage Login=new LoginPage(driver);
		driver.get("https://automationexercise.com/");

		Assert.assertTrue(home.isHomePageLogoVisible(),"Home page not visible");
		home.clickSignupLogin();
		
		Assert.assertTrue(Login.isLoginYourAccCont(),"Login content not available");           
		
		Login.enterEmailandPass("nani2@yopmail.com", "Tester1*");
		Login.ClickLoginBtn();
		
		Assert.assertTrue(Login.isUserName(),"user name not displayed");
		
		Login.logoutBtn();
		
		Assert.assertTrue(Login.isLoginYourAccCont(),"Login content not available"); 
		System.out.println("Sucessfully verifiyed logout and user navigated to login page.");

	}

}
