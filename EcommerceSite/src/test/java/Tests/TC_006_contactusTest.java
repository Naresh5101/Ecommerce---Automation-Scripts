package Tests;

import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.contactUsFormPage;
import Pages.homePage;

public class TC_006_contactusTest extends BaseTest{
	
	/*
	 * 1. Launch browser
	 *  2. Navigate to url 'http://automationexercise.com' 
	 *  3.Verify that home page is visible successfully 
	 *  4. Click on 'Contact Us' button
	 * 5. Verify 'GET IN TOUCH' is visible 
	 * 6. Enter name, email, subject and message
	 * 7. Upload file 
	 * 8. Click 'Submit' button
	 *  9. Click OK button 
	 *  10. Verify success
	 * message 'Success! Your details have been submitted successfully.' is visible
	 * 11. Click 'Home' button and verify that landed to home page successfully
	 */
	
	@Test
	public void contactUs() throws InterruptedException {
	homePage home = new homePage(driver);
	//LoginPage Login=new LoginPage(driver);
	contactUsFormPage ContactUs = new contactUsFormPage(driver);
	driver.get("https://automationexercise.com/");
	
	Assert.assertTrue(home.isHomePageLogoVisible(),"Home page not visible");
	ContactUs.contactusBtn();
	Assert.assertTrue(ContactUs.isgetinTouchVisible(),"Get in touch not visible");
	
	ContactUs.enterName("Naresh");
	ContactUs.enterEmail("nagdg@yopmail.com");
	ContactUs.enterSubject("enquiry course");
	ContactUs.enterMessage("automation course");
	ContactUs.uploadFile("C:\\Users\\code\\Videos\\video phenowise\\A.png");
	ContactUs.submitBtnClick();
	
	ContactUs.clickOkBtn();
	Thread.sleep(3000);
	Assert.assertTrue(ContactUs.isSucessmessageVisible(),"sucessmessage not visible");
	
	ContactUs.homeBtnClick();
	System.out.println("sucessfully verified Contact Us page");
	
	
	
	
	
	
	
	
	
	}
	
	

}
