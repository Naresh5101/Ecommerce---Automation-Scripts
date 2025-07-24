package Pheno;

import java.util.ArrayList;
import java.util.List;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SignUp {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); 
		driver.get("https://qa.phenowise.com");

		driver.findElement(By.xpath("//span[text()='Sign Up']")).click();
		driver.findElement(By.id("firstName")).sendKeys("Naresh");

		driver.findElement(By.id("lastName")).sendKeys(" J");
		driver.findElement(By.xpath("//input[@placeholder='mm/dd/yyyy']")).click();

		WebElement yearDropdown = driver.findElement(By.xpath("//select[@class='react-datepicker__year-select']"));
		Select dropdown= new Select(yearDropdown);
		dropdown.selectByValue("2000");
		
		WebElement MonthDropdown = driver.findElement(By.xpath("//select[@class='react-datepicker__month-select']"));
		Select Mnthdropdown= new Select(MonthDropdown);
		Mnthdropdown.selectByValue("6");
		
		
	      List<WebElement>  DateList = driver.findElements(By.xpath("//div[@class='react-datepicker__month']"));
	        
	      
	      for( WebElement Date :DateList) {
	    	 if( Date.getText().equals("6"));
	    	 //System.out.println(Date.getText());
	    	  Date.click();
	    	  break;
	    	  
	     }
 
	      
	      WebElement region =driver.findElement(By.id("region"));
	      Select Country= new Select(region);
	      Country.selectByValue("US");
	      
	     WebElement Laung = driver.findElement(By.name("preference_language"));
	     Select Lang= new Select(Laung);
	     Lang.selectByVisibleText("English");
	     
	     
	     JavascriptExecutor js= (JavascriptExecutor) driver;
	     js.executeScript("window.scrollBy(0,1000);");
	     
	     Thread.sleep(3000);
	     
	       WebElement Cat =driver.findElement(By.name("user_type"));
	       Select Category = new Select(Cat);
	       Category.selectByVisibleText("Caregiver");
	       driver.findElement(By.id("agreeToTermsCommission")).click();
	       driver.findElement(By.xpath("//button[text()='Next']")).click();
	       
	       //2nd page
	       driver.findElement(By.id("email")).sendKeys("qaphenoacc0y@yopmail.com");
	       
	       driver.findElement(By.id("password")).sendKeys("Tester1*");
	       driver.findElement(By.xpath("//div[contains(@class,'phone-input-container')]//input")).sendKeys("8489210058");
	       driver.findElement(By.id("address")).sendKeys("Valasaravaakam");
	        WebElement Country1=driver.findElement(By.name("country"));
	        Select Count = new Select(Country1);
	        Count.selectByValue("American Samoa");
	        
	        WebElement state =driver.findElement(By.name("state"));
	        Select Ste = new Select(state);
	        Ste.selectByValue("Tutuila");
	        
	        
	        WebElement City =driver.findElement(By.name("city"));
	        City.sendKeys("chennai");

	        
	        WebElement ZipCode =driver.findElement(By.id("zipCode"));
	        ZipCode.sendKeys("600087");
	        
	        driver.findElement(By.id("agreement")).click();
	        driver.findElement(By.id("fullname")).sendKeys("Naresh j");
	        driver.findElement(By.xpath("//button[text()='Next']")).click();
	        
	        Thread.sleep(5000); 
	        
	        
	        
	     // 2. Open new tab using JavaScript
	        ((JavascriptExecutor) driver).executeScript("window.open()");

	        // 3. Switch to the new tab
	        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
	        driver.switchTo().window(tabs.get(1)); // switch to second tab

	        // 4. Load YOPMail in the new tab
	        driver.get("https://yopmail.com/");
	        driver.findElement(By.xpath("//input[@id='login']")).sendKeys("qaphenoacc0y@yopmail.com");
	        driver.findElement(By.xpath("//i[@class='material-icons-outlined f36']")).click();
	        
	        
	     // 1. Switch to the iframe first
	        driver.switchTo().frame("ifmail");

	        // 2. Locate the paragraph that contains the OTP
	        WebElement otpElement = driver.findElement(By.xpath("//p[contains(text(),'Your verification code is')]"));

	        // 3. Extract and print the OTP text
	        String otpText = otpElement.getText(); // e.g., "Your verification code is 473054."
	        System.out.println("OTP Text: " + otpText);

	        // 4. Extract only the numeric part (OTP) using regex
	        String otp = otpText.replaceAll("\\D+", ""); // removes all non-digit characters
	        System.out.println("Extracted OTP: " + otp);

	        // 5. Switch back to the main content if needed
	        driver.switchTo().defaultContent();
	        
	        
	        // 5. Switch back to first tab (Phenowise)
	        driver.switchTo().window(tabs.get(0));

	        // 6. Paste OTP into OTP input field (adjust XPath as needed)
	        WebElement otpInput = driver.findElement(By.xpath("//input[@id='email-address']"));
	        otpInput.sendKeys(otp);

	        System.out.println("OTP pasted successfully!");
	        
	        
	        driver.findElement(By.xpath("//button[text()='Verify']")).click();
	        
	        Thread.sleep(8000);
	        
	        
	        
	        driver.findElement(By.xpath("//button[text()='Subscribe for free trial']")).click();
	        
	        //driver.findElement(By.id("email")).sendKeys("Gopistgacc@yopmail.com");
	        driver.findElement(By.id("cardNumber")).sendKeys("4242424242424242");
	        driver.findElement(By.id("cardExpiry")).sendKeys("10/30");
	        driver.findElement(By.id("cardCvc")).sendKeys("737");
	        driver.findElement(By.id("billingName")).sendKeys("TesterMisterDon");
	        Thread.sleep(2000);
	        WebElement submit =driver.findElement(By.xpath("//div[@class='SubmitButton-IconContainer']"));
	        JavascriptExecutor js1 = (JavascriptExecutor) driver;
	        js1.executeScript("arguments[0].scrollIntoView(true);", submit);
	        Thread.sleep(3000);
	        submit.click();
	        
	        
	        
	        

	        
	        
	        

	       
	      
		
		
        


	}

}
