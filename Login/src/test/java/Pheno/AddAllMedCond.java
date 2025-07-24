package Pheno;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class AddAllMedCond extends PatientData {

	
	 @Test(priority = 3)
		
		void AddAlllmedcond() throws InterruptedException {
			
		 driver.findElement(By.xpath("//label[normalize-space()='+ Add Condition']")).click();
		    Thread.sleep(2000);

		    // 2. Type condition keyword to filter suggestions
		    WebElement AddmedButton = driver.findElement(By.xpath(
		        "//div[contains(@class, 'addConditionModel')]//input[contains(@placeholder, 'Start typing to search')]"));
		    AddmedButton.sendKeys("Cough");
		    Thread.sleep(2000); // Give time for suggestions to load

		    // 3. Get total number of conditions initially
		    List<WebElement> allItems = driver.findElements(
		        By.xpath("//div[contains(@class,'d-flex align-items-baseline flex-wrap')]//label"));
		    int count = allItems.size();
		    System.out.println("Total Conditions: " + count);
		   
		    
		    Thread.sleep(5000);

		    // 4. Loop and click each condition one by one
		    for (int i = 0; i < count; i++) {

		        // Re-open modal each time
		        if (i > 0) {
		            driver.findElement(By.xpath("//label[normalize-space()='+ Add Condition']")).click();
		            Thread.sleep(1500);
		            AddmedButton = driver.findElement(By.xpath(
		                "//div[contains(@class, 'addConditionModel')]//input[contains(@placeholder, 'Start typing to search')]"));
		            AddmedButton.sendKeys("Cough");
		            Thread.sleep(9000);
		        }

		        // Re-fetch the elements (because DOM refreshes)
		        allItems = driver.findElements(By.xpath(
		            "//div[contains(@class,'d-flex align-items-baseline flex-wrap')]//label"));

		        if (i < allItems.size()) {
		            WebElement condition = allItems.get(i);
		            String label = condition.getText();
		            System.out.println("Selecting: " + label);

		            condition.click(); // click the checkbox or label
		            Thread.sleep(3000);

		            // Click choose button
		            driver.findElement(By.xpath("//button[contains(@class,'popupChooseBtn')]")).click();
		            Thread.sleep(5000);

		            System.out.println("Successfully added: " + label);
		        }
		    }

		    System.out.println("✅ All medical conditions added successfully!");
		}}
