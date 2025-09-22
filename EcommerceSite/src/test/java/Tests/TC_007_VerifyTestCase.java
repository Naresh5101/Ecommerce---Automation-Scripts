package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.homePage;
import Pages.testCasePage;

public class TC_007_VerifyTestCase extends BaseTest {
	@Test
	public void verifyTestCase() {
		// Initialize page objects
		homePage Home = new homePage(driver);
		testCasePage testCs = new testCasePage(driver);

		// Launch browser
		driver.get("https://automationexercise.com/");
		Assert.assertTrue(Home.isHomePageVisible(), "Home page is not visible");

		testCs.testCaseBtnClick();
		Assert.assertTrue(testCs.testcaseContent(), "test case not available");
		System.out.println("user navigated test case page sucessfully!! ");

	}

}
