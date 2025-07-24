package PaymentPage;

import org.apache.poi.ss.usermodel.*;  
import org.apache.poi.xssf.usermodel.XSSFWorkbook;  
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;  
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;  
import org.openqa.selenium.support.ui.WebDriverWait;  

import java.io.File;  
import java.io.FileInputStream;  
import java.io.IOException;  
import java.time.Duration;

public class PaymentAutomation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		  // Initialize WebDriver  
        WebDriver driver = new EdgeDriver(); 
        driver.manage().deleteAllCookies();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));  

        // Load the Excel file  
        String excelFilePath = "src/test/java/PaymentPage/user_data.xlsx"; // Path to your Excel file  
        
        try (FileInputStream inputStream = new FileInputStream(new File(excelFilePath))) {  
            Workbook workbook = new XSSFWorkbook(inputStream);  
            Sheet firstSheet = workbook.getSheetAt(0);  
            int rowCount = firstSheet.getPhysicalNumberOfRows();  

            // Loop through each row in the Excel file  
            for (int i = 1; i < rowCount; i++) { // Start from row 1 to skip the header  
                Row row = firstSheet.getRow(i);  
                String email = row.getCell(0).getStringCellValue();  
                String password = row.getCell(3).getStringCellValue();  

                try {  
                    // Open the login page  
                    driver.get("https://qa.phenowise.com/auth/signin");  

                    // Enter email  
                    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='email-address']"))).sendKeys(email);  
                    // Enter password  
                    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='password']"))).sendKeys(password); 
                    JavascriptExecutor js = (JavascriptExecutor) driver;
                	  js.executeScript("window.scrollBy(0,1500)"); 
                    
                    //Click Checkbox
                    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='agreement']"))).click(); 
                    
                    // Click the login button  
                    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Proceed']"))).click();  
                    
                   

                    // Navigate to the payment page  
                    Thread.sleep(9000);
                    
        	       /* driver.findElement(By.xpath("//button[text()='Subscribe for free trial']")).click();
        	        
        	        driver.findElement(By.id("email")).sendKeys(email);
        	        driver.findElement(By.id("cardNumber")).sendKeys("4242424242424242");
        	        driver.findElement(By.id("cardExpiry")).sendKeys("10/30");
        	        driver.findElement(By.id("cardCvc")).sendKeys("737");
        	        driver.findElement(By.id("billingName")).sendKeys("TesterMisterDon");
        	        JavascriptExecutor js1 = (JavascriptExecutor) driver;
                	  js1.executeScript("window.scrollBy(0,1500)"); 
        	        driver.findElement(By.xpath("//div[@class='SubmitButton-IconContainer']")).click();
        	         */

                } catch (Exception e) {  
                    System.err.println("Error processing payment for: " + email);  
                    e.printStackTrace();  
                } finally {  
                    // Logout if necessary  
                    driver.get("https://yourwebsite.com/logout"); // Adjust based on your site   
                }  
            }  

            workbook.close(); // Close the workbook  

        } catch (IOException e) {  
            e.printStackTrace();  
        } finally {  
            // Close the driver  
            driver.quit();  
        }  
    }  

}
