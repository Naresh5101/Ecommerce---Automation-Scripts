package TestingPheno;

import java.util.List;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.devtools.v132.performance.Performance;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class LoginTest {
	WebDriver driver;
	//Login page test case:
  @Test(priority=1)
  public void Login() throws InterruptedException {
	  
	    driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://staging.phenowise.com/auth/signin");
		driver.findElement(By.xpath("//input[@id='email-address']")).sendKeys("nareshkumar@codenatives.com");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Tester1*");
		driver.findElement(By.xpath("//input[@name='agreement']")).click();
		Thread.sleep(2000);
		
		/*JavascriptExecutor js= (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,5000);");*/
		
		Actions actions = new Actions(driver);
		actions.sendKeys(org.openqa.selenium.Keys.PAGE_DOWN).perform();
		driver.findElement(By.xpath("//button[text()='Proceed']")).click();
		Thread.sleep(9000);
	   driver.findElement(By.xpath("//button[contains(@class,'header-user-thumb')]//div[contains(@class,'avatar-initials')]")).click();
	   
	   System.out.println("sucessfully clicked profile image");
        		 
		//Thread.sleep(60000);
 }
  
  @Test(priority=2)
        public void setting() throws InterruptedException {
	   driver.findElement(By.xpath("//a[text()='Settings']")).click();
	   driver.findElement(By.xpath("//div[contains(@class,'setting-side-tab')]//label[text()='Organization Profile']")).click();
	   Thread.sleep(4000);
	   driver.findElement(By.xpath("//div[normalize-space(@class)='flag us']")).click();
	  List <WebElement> allcountryflag = driver.findElements(By.xpath("//ul[normalize-space(@class)='country-list']"));
	  //for(WebElement flags: allcountryflag) {
			// System.out.println(flags.getText()); 
	  
	  boolean foundCountry = false; // Flag to check if the country was found  
      for (WebElement flag : allcountryflag) {  
          String flagName = flag.getText().trim(); // Get and trim the flag name  
          System.out.println(flagName); // Print for debugging  
          
          // Check if the country matches  
          if (flagName.equalsIgnoreCase("india")) {  
              flag.click();  // Click on the chosen country flag  
              foundCountry = true; // Set found flag to true  
              break; // Exit loop after 
	  }
 }
  }}
	  

	
  
  
  
  

