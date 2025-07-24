package Nakuri;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class applyJob {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver= new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.naukri.com/");

        // Login steps (omit for brevity, assuming login is successful)
        driver.findElement(By.id("login_Layer")).click();
        driver.findElement(By.xpath("//input[@placeholder='Enter your active Email ID / Username']")).sendKeys("nkumartpevr.nk@gmail.com");
        driver.findElement(By.xpath("//input[@placeholder='Enter your password']")).sendKeys("Nk@510115114306");
        driver.findElement(By.xpath("//button[text()='Login']")).click();

        // Search job
        driver.findElement(By.xpath("//span[text()='Search jobs here']")).click();
        driver.findElement(By.xpath("//input[normalize-space(@placeholder)='Enter keyword / designation / companies']")).sendKeys("Quality assurance engineer");
        Thread.sleep(1000);
        driver.findElement(By.xpath("//span[@class='ni-gnb-icn ni-gnb-icn-expand-more']")).click();
        driver.findElement(By.xpath("//li[@title='2 years']")).click();
        driver.findElement(By.xpath("//button[@class='nI-gNb-sb__icon-wrapper']")).click();
        
        driver.findElement(By.xpath("//button[@id='filter-sort']//i")).click();
		driver.findElement(By.xpath("//ul//li[@title='Date']")).click();

        // Collect job elements
        List<WebElement> jobs = driver.findElements(By.xpath("//div[@id='listContainer']//div[@class='styles_jlc__main__VdwtF']//div[@data-job-id]"));
        System.out.println("Total jobs: " + jobs.size());

        int maxJobsToOpen = Math.min(20, jobs.size());
        List<String> originalWindowHandles = new ArrayList<>(driver.getWindowHandles());

        // Open first 20 jobs in new tabs using JavaScript
        for (int i = 0; i < maxJobsToOpen; i++) {
            WebElement job = jobs.get(i);
            try {
                WebElement link = job.findElement(By.xpath(".//a[contains(@href, '')]")); // Adjust XPath if needed
                String url = link.getAttribute("href");
                ((JavascriptExecutor) driver).executeScript("window.open(arguments[0], '_blank');", url);
            } catch (Exception e) {
                System.out.println("Failed to open job at index " + i);
            }
        }

        // Get all current window handles
        List<String> allHandles = new ArrayList<>(driver.getWindowHandles());

        // For each window, switch, wait for "Apply" button, and click/download
        for (String handle : allHandles) {
            driver.switchTo().window(handle);
            try {
                // Wait for the page to load and "Apply" button to be visible
                WebDriverWait waitTab = new WebDriverWait(driver, Duration.ofSeconds(3));
                WebElement applyBtn = waitTab.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[@class='styles_jhc__apply-button-container__5Bqnb']//button[@id='apply-button']")));

                // Click the "Apply" button
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", applyBtn); // Scroll to button
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", applyBtn);
                System.out.println("Clicked Apply in window: " + driver.getTitle());

                Thread.sleep(2000); // Wait a bit to simulate processing
            } catch (Exception e) {
                System.out.println("No 'Apply' button or error in window: " + driver.getTitle() + " - " + e.getMessage());
                // Close tab if no apply button found or error occurs
                driver.close();
            }
        }

        // Shut down remaining tabs/windows or quit
        driver.quit();
    }
}