package Ecommerce;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class TC_001_RegisterUser {

	public static void main(String[] args) {
		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		BrowserContext brContext = browser.newContext();
		Page page = brContext.newPage();

		page.navigate("http://automationexercise.com");

		/* 6. Enter name and email address 7. Click
		 * 'Signup' button 8. Verify that 'ENTER ACCOUNT INFORMATION' is visible
		 */

		// Verify that home page is visible successfully
		String ActualTitle = page.title();
		String ExpectedTitle = "Automation Exercise";
		// System.out.println(pageTitle);
		if (ActualTitle.equals(ExpectedTitle)) {
			System.out.println("Title matched: home page sucessfully launched");
		} else {
			System.out.println("title not match");
		}
		
		
		//Click on 'Signup / Login' button
		page.locator("text=Signup / Login").click();
		
		//Verify 'New User Signup!' is visible
		Locator signupVis=page.locator("div.signup-form h2");
		
		if(signupVis.isVisible()) {
			System.out.println(signupVis.textContent() +"is visible on the page.");
		}
		else {
			System.out.println("New User Signup!' is NOT visible on the page.");
		}}
		
		//6. Enter name and email address
		
		
	}

		
		
		
		
		
		
		
		
		
		
		
		
		
		

	
	
	


