package DataProviderDemo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DataProvider {
	
	WebDriver driver;
	
	@BeforeClass
	void start() {
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
	}
	
	@Test(dataProvider = "dp")
	void testLogin(String Email, String Pass) throws InterruptedException {
		driver.get("https://qa.phenowise.com/auth/signin");
		driver.findElement(By.xpath("//input[@id='email-address']")).sendKeys(Email);
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys(Pass);
		driver.findElement(By.xpath("//input[@name='agreement']")).click();
		Thread.sleep(2000);
		JavascriptExecutor js= (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,5000);");
		driver.findElement(By.xpath("//button[text()='Proceed']")).click();
	Thread.sleep(9000);
		
	}

	@AfterClass
	void logout() {
		driver.close();
	}
		
	
	@org.testng.annotations.DataProvider(name="dp", indices = {0,3})
		Object[][] logindata()
	{
			
			Object data [][]= {
					            { "Test@gmail.com", "Tester1*"},
					            {"Ngyveivf@gmail.com", "Tester1t5" },
					            {"phenowise08@yopmail.com","Tester1*"},
					            {"fueowbef@yopmail.com"," Tester1*"},
					
					          };
			return data;
			
		}
		
	}

