package Tests;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.LoginPage;
import Pages.homePage;

public class TC_002_LoginUserValidCredentials extends BaseTest {
	@Test
	public void loginUserTest() {
		homePage home = new homePage(driver);
		LoginPage Login=new LoginPage(driver);
		driver.get("https://automationexercise.com/");

		Assert.assertTrue(home.isHomePageLogoVisible(),"Home page not visible");
		home.clickSignupLogin();
		
		Assert.assertTrue(Login.isLoginYourAccCont(),"Login content not available");           
		
		Login.enterEmailandPass("nani2@yopmail.com", "Tester1*");
		Login.ClickLoginBtn();
		
		Assert.assertTrue(Login.isUserName(),"user name not displayed");
		
		/*
		 * TakesScreenshot ts=(TakesScreenshot)driver; File Screenshot =
		 * ts.getScreenshotAs(OutputType.FILE); String destDir = "screenshots"; //
		 * relative to project root, create if needed String fileName =
		 * "TC_002_LoginUserValidCredentials.png"; Path destPath = Paths.get(destDir,
		 * fileName); // Ensure directory exists and copy the file try {
		 * Files.createDirectories(destPath.getParent());
		 * Files.copy(Screenshot.toPath(), destPath);
		 * System.out.println("Screenshot saved to: " + destPath.toAbsolutePath()); }
		 * catch (IOException e) { e.printStackTrace(); }
		 */
		// Take screenshot and save to a file
		
		//another method
		String timestamp = new SimpleDateFormat("dd-MMM-yyyy_hh-mm-ss_a").format(new Date());
		File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File destFile = new File("screenshots/TC_002_LoginUserValidCredentials_" + timestamp + ".png");

		try {
		    FileUtils.copyFile(srcFile, destFile);
		    System.out.println("Screenshot saved to: " + destFile.getAbsolutePath());
		} catch (IOException e) {
		    e.printStackTrace();
		}
		  
		  
		  
		  
		  

		
		
		
		
		
		

		
		
		
	}
	
	

}
