package Pheno;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LogTest {
	WebDriver driver;
  @Test(priority=1)
  public void Login() throws InterruptedException {
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  driver.get("https://staging.phenowise.com/auth/signin");
	  WebElement Email=driver.findElement(By.xpath("//input[@id='email-address']"));
	  Email.sendKeys("phenowise07@yopmail.com");
	  WebElement Password=driver.findElement(By.xpath("//input[@id='password']"));
	  Password.sendKeys("Tester1*");
	  WebElement Checkbox=driver.findElement(By.xpath("//input[@name='agreement']"));
	  Checkbox.click();
	  JavascriptExecutor js = (JavascriptExecutor) driver;
	  js.executeScript("window.scrollBy(0,1500)"); 
	  Thread.sleep(3000);
	  WebElement Proceed=driver.findElement(By.xpath("//button[text()='Proceed']"));
	  Proceed.click();
	  System.out.println("Sucessfully logged user");
	  Thread.sleep(10000);

	  driver.findElement(By.xpath("//button[normalize-space()='Accept All']")).click();
	  Thread.sleep(2000);
	  
	  /*driver.findElement(By.xpath("//div[@class='header-user-thumb-image avatar-initials']")).click();
	  Thread.sleep(2000);
      driver.findElement(By.xpath("//a[normalize-space()='MyHealthNFT']")).click();*/
	  
	  driver.findElement(By.xpath("//div[contains(@class,'col-xs-12 cursor-pointer')]")).click();
	  Thread.sleep(10000);
	  
	  driver.findElement(By.xpath("(//div[contains(@class,'patient-list card-three-section')]/child::div[contains(@class,'col-xs-12')])[1]")).click();
	  
	  
	  
	  
  }
}
