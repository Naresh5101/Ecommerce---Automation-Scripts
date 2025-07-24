package ParallelAndSequentialExecution;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.GeckoDriverInfo;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class MultiBrowserExecution {
	
	
	WebDriver driver;
	@BeforeClass
	@Parameters({"browser"})
	void Setup(String br) throws InterruptedException {
		
		switch(br) {
		case "chrome":driver=new ChromeDriver();break;
		case "edge": driver=new EdgeDriver();break;
		case "firefox": driver = new FirefoxDriver();break;
		default: System.out.println("Invalid browser");return;	
		}
		
		//driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://qa.phenowise.com/auth/signin");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@id='email-address']")).sendKeys("phenowise08@yopmail.com");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Tester1*");
		driver.findElement(By.xpath("//input[@name='agreement']")).click();
		Thread.sleep(2000);
		JavascriptExecutor js= (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,5000);");
		driver.findElement(By.xpath("//button[text()='Proceed']")).click();
		Thread.sleep(9000);
	   driver.findElement(By.xpath("//button[contains(@class,'header-user-thumb')]//div[contains(@class,'avatar-initials')]")).click();
	   
	   System.out.println("sucessfully clicked profile image");
        		 
		
	}

	@Test
	void EnterCredentials() {
		System.out.println("Email & password enterd");
	}
	
	
	@AfterClass
	void CloseBrowser() {
		driver.quit();
	}
}
