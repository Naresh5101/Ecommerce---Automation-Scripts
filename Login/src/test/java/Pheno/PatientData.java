package Pheno;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class PatientData extends LogTest {
	//WebDriver driver;
	@Test(priority=2)
	void PatientMedCondition() throws InterruptedException{
		
		
	  driver.findElement(By.xpath("//label[normalize-space()='Manage Medical Conditions']")).click();
	  System.out.println("medical condition clicked");
	  Thread.sleep(3000); 

	// driver.quit();
	  
		
	}

}
