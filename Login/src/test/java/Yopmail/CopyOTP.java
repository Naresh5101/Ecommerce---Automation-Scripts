package Yopmail;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CopyOTP {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		 WebDriver driver = new ChromeDriver();
		 // 1. Open the signup page
        driver.manage().window().maximize();
        driver.get("https://qa.phenowise.com/home");

        // 2. Open new tab using JavaScript
        ((JavascriptExecutor) driver).executeScript("window.open()");

        // 3. Switch to the new tab
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1)); // switch to second tab

        // 4. Load YOPMail in the new tab
        driver.get("https://yopmail.com/");
        driver.findElement(By.xpath("//input[@id='login']")).sendKeys("swethaphenofirstautomation01");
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
        
        
        
        }

}
