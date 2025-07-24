package PageObjectModule;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginTest {
	WebDriver driver;
	
	
	//setup the browser
	@BeforeClass
	void setup() {
		   driver=new ChromeDriver();
		   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		   driver.manage().window().maximize();
		   driver.get("https://staging.phenowise.com/auth/signin");
		}
	
	//pass the test cases 
	@Test
	void Login() throws InterruptedException 
	
	{
		/*LoginPage Log=new LoginPage(driver);//Normal POM

		Log.setEmail("nareshkumar@codenatives.com");
		Log.setPassword("Tester1*");
		Log.checkboxClick();
		Log.scrollPage();
		Log.proceedClick();
		Assert.assertEquals(driver.getTitle(), "Phenowise - Comprehensive Healthcare Platform");
	}*/
	
	
	LoginPagePageFactory Log=new LoginPagePageFactory(driver);//Using Page Factory
	
	Log.setEmail("phenowise05@yopmail.com");
	Log.setPassword("Tester1*");
	Log.checkboxClick();
	Log.scrollPage();
	Log.proceedClick();
	Assert.assertEquals(driver.getTitle(), "Phenowise - Comprehensive Healthcare Platform");
	
	Thread.sleep(3000);
	
	
	//Header Setting icon click navigate to patient creation page 
    


	UserProfileClick UserHeader=new UserProfileClick(driver);
	UserHeader.ToastmessageClose();
	UserHeader.UserProfile();
	UserHeader.clickSettings();
	//UserHeader.ClickAddRemovePatientsTab();Thread.sleep(3000);
    //UserHeader.ClickaddRemoveButton();
	
	//Increase Subscription
	SubscriptionIncreaseAndDecrease Increase=new SubscriptionIncreaseAndDecrease(driver);
	Increase.BillingAndSubscriptionTab();
	Increase.UpgradeDowngradeButton();
	Increase.IncreaseDecreaseTxtBox("36");
	Increase.UpgradeButtonClick();
	Thread.sleep(9000);
	Increase.Downgrade();
	Increase.subCountdown("21");
	Increase.DowngradeButton();


	
}

	@AfterClass
	void tearDown() throws InterruptedException {
		Thread.sleep(8000);
		//driver.quit();
	}
	

}
