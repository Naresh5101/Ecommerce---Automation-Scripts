package Nakuri;


import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.naukri.com/");
		
		driver.findElement(By.id("login_Layer")).click();
		driver.findElement(By.xpath("//input[@placeholder='Enter your active Email ID / Username']")).sendKeys("nkumartpevr.nk@gmail.com");
		driver.findElement(By.xpath("//input[@placeholder='Enter your password']")).sendKeys("Nk@510115114306");
		driver.findElement(By.xpath("//button[text()='Login']")).click();
		//Thread.sleep(5000);
		
	    WebElement searchJobs =driver.findElement(By.xpath("//span[text()='Search jobs here']"));
	    searchJobs.click();
		
		
		driver.findElement(By.xpath("//input[normalize-space(@placeholder)='Enter keyword / designation / companies']")).sendKeys("software quality analyst");
		driver.findElement(By.xpath("//span[@class='ni-gnb-icn ni-gnb-icn-expand-more']")).click();
		driver.findElement(By.xpath("//li[@title='2 years']")).click();
		driver.findElement(By.xpath("//button[@class='nI-gNb-sb__icon-wrapper']")).click();
		
		//driver.findElement(By.xpath("//button[@id='filter-sort']//i")).click();
		//driver.findElement(By.xpath("//ul//li[@title='Date']")).click();
		
		List<WebElement> elements = driver.findElements(By.xpath("//div[@id='listContainer']//div[@class='styles_jlc__main__VdwtF']//div[@data-job-id]"));
		
		System.out.println("Total jobs:" + elements.size());
		
		
		List<WebElement> jobs = driver.findElements(By.xpath("//div[@id='listContainer']//div[@class='styles_jlc__main__VdwtF']//div[@data-job-id]"));

		for (WebElement job : jobs) {
		    // Find the clickable link/button within the job element that opens the job details
		    WebElement link = null;
		    try {
		        link = job.findElement(By.xpath(".//a[contains(text(),'Apply') or contains(@href,'')]")); // Adjust as per actual HTML
		    } catch (NoSuchElementException e) {
		        System.out.println("Link not found for a particular job");
		        continue;
		    }

		    // Use JavaScript to open the link in a new tab
		    String url = link.getAttribute("href");
		    ((JavascriptExecutor) driver).executeScript("window.open(arguments[0], '_blank');", url);
		}

		// Switch to each new tab and perform required actions
		ArrayList<String> windows = new ArrayList<>(driver.getWindowHandles());

		for (String windowHandle : windows) {
		    driver.switchTo().window(windowHandle);
		    // Perform actions on each tab
		    System.out.println("Title: " + driver.getTitle());
		    // Close tab if needed
		    // driver.close();
		}
		
		
		
		
		
		//secound
		
		List<WebElement> applyButtons = driver.findElements(By.xpath("//div[@class='styles_jhc__apply-button-container__5Bqnb']//button[@id='apply-button']"));

		// Loop through each button and click via JavaScript
		for (WebElement button : applyButtons) {
		    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
		    // Optional: add small delay if needed, e.g.,
		    // Thread.sleep(500);
		}
		
		
		
		
		

		
		

		

	}

}
