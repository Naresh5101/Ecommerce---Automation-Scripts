package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Credential1 {
    private WebDriver driver;  

	//public static void main(String[] args) {
		// TODO Auto-generated method stub

	
	private By usernameField = By.id("email-address"); // Replace with actual ID  
    private By passwordField = By.id("password"); // Replace with actual ID  
    private By checkBoxField = By.name("agreement");
    private By loginButton = By.xpath("//button[@type='submit']"); // Replace with actual XPath  

    // Constructor to initialize WebDriver  
    public Credential1(WebDriver driver) {  
        this.driver = driver;  
    }  

    // Method to enter username  
    public void enterUsername(String username) {  
        WebElement usernameElement = driver.findElement(usernameField);  
        usernameElement.clear(); // Clear existing text  
        usernameElement.sendKeys(username);  
    }  

    // Method to enter password  
    public void enterPassword(String password) {  
        WebElement passwordElement = driver.findElement(passwordField);  
        passwordElement.clear(); // Clear existing text  
        passwordElement.sendKeys(password);  
    }  
    
    // Method to Checkbox password  
    public void clickCheckBox() throws InterruptedException {  
        WebElement checkBoxElement = driver.findElement(checkBoxField);  
       // checkBoxElement.clear(); // Clear existing text 
        JavascriptExecutor js= (JavascriptExecutor)driver;
        js.executeScript("arguments[0].scrollIntoView(true);",checkBoxElement);
        Thread.sleep(3000);
        checkBoxElement.click();
    }  

    // Method to click the login button  
    public void clickLogin() {  
        driver.findElement(loginButton).click();  
    }  

	}


