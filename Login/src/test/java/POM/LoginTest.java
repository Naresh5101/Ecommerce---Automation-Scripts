package POM;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import POM.Credential1;

public class LoginTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 WebDriver driver = new ChromeDriver();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 driver.manage().window().maximize();

	        try {  
	            // Navigate to the login page  
	            driver.get("https://staging.phenowise.com/auth/signin"); // Replace with actual login URL  

	            // Create an instance of the Credentials 
	            Credential1 loginPage = new Credential1(driver);  

	            // Perform actions using the page object methods  
	            loginPage.enterUsername("nareshAutostag001@yopmail.com"); // Replace with actual username  
	            loginPage.enterPassword("Tester1*"); // Replace with actual password 
	            loginPage.clickCheckBox();
	            loginPage.clickLogin(); // Click the login button  
	            
	            Thread.sleep(9000);

	            AcceptCookies loginpage1=new AcceptCookies(driver);
	            loginpage1.accept();
	            loginpage1.ClickaddFirstPatient();
	            Thread.sleep(5000);
	            loginpage1.addPatient();
	            
	            basicDetails loginpage2=new basicDetails(driver);
	            loginpage2.BasicDetails();
	            


	            // Add assertions to verify successful login  

	        } 
	        catch (Exception e) {  
	            e.printStackTrace();  
	        } finally {  
	            // Close the browser  
	           // driver.quit();  
	        }  
	    }  

	}


