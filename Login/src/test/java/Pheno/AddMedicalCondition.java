package Pheno;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class AddMedicalCondition extends PatientData {
	
	@Test(priority = 3)
	
	void Addmedcond() throws InterruptedException {
		
		driver.findElement(By.xpath("//label[normalize-space()='+ Add Condition']")).click();
		Thread.sleep(3000);
		
		WebElement AddmedButton =driver.findElement(By.xpath
		("//div[contains(@class, 'addConditionModel')]//input[contains(@placeholder, 'Start typing to search')]"));
		AddmedButton.sendKeys("fever");
		Thread.sleep(9000);
		
		
	
	   //Print all list of conditions
	   List<WebElement> allItems = driver.findElements(By.xpath("//div[contains(@class,'d-flex align-items-baseline flex-wrap')]//label"));
	// Print each element's text
	   for (WebElement item : allItems) {
	       System.out.println(item.getText());
	   }
	   Thread.sleep(9000);
	   //compare condition and choose 
	   for (WebElement item : allItems) {
		    String labelText = item.getText().trim();

		    if (labelText.equals("Viral hemorrhagic fevers")) {
		        item.click(); // This will click the label, which usually triggers the radio button
		        //Thread.sleep(5000);
		        System.out.println("Clicked on: " + labelText);
		        break; // Stop loop after clicking
		    }
		    
		   }
	  // Thread.sleep(9000);
	    driver.findElement(By.xpath("//button[contains(@class,'align-items-center popupChooseBtn')]")).click();
	    Thread.sleep(2000);
	    System.out.println("Sucessfully added medical condition");
	    
	    
	    
	    //Verify already added condition
	   // System.out.println(driver.findElement(By.xpath("//div[@class='Toastify']")).getText());
	    
	    
	    
	   
	
	}}
