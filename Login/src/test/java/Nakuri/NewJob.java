package Nakuri;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class NewJob {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver= new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.naukri.com/");

        // Login steps (update with your credentials)
        driver.findElement(By.id("login_Layer")).click();
        driver.findElement(By.xpath("//input[@placeholder='Enter your active Email ID / Username']")).sendKeys("nkumartpevr.nk@gmail.com");
        driver.findElement(By.xpath("//input[@placeholder='Enter your password']")).sendKeys("Nk@510115114306");
        driver.findElement(By.xpath("//button[text()='Login']")).click();

        // Search job
        driver.findElement(By.xpath("//span[text()='Search jobs here']")).click();
        driver.findElement(By.xpath("//input[normalize-space(@placeholder)='Enter keyword / designation / companies']")).sendKeys("QA analyst");
        Thread.sleep(1000);
        driver.findElement(By.xpath("//span[@class='ni-gnb-icn ni-gnb-icn-expand-more']")).click();
        driver.findElement(By.xpath("//li[@title='2 years']")).click();
        driver.findElement(By.xpath("//button[@class='nI-gNb-sb__icon-wrapper']")).click();

        // Apply sort filter if needed
        driver.findElement(By.xpath("//button[@id='filter-sort']//i")).click();
        driver.findElement(By.xpath("//ul//li[@title='Date']")).click();

        // Collect job elements
        List<WebElement> jobs = driver.findElements(By.xpath("//div[@id='listContainer']//div[@class='styles_jlc__main__VdwtF']//div[@data-job-id]"));
        System.out.println("Total jobs: " + jobs.size());

        int maxJobsToOpen = Math.min(20, jobs.size());
        List<String> originalWindowHandles = new ArrayList<>(driver.getWindowHandles());

        // Open first 20 jobs in new tabs
        for (int i = 0; i < maxJobsToOpen; i++) {
            WebElement job = jobs.get(i);
            try {
                WebElement link = job.findElement(By.xpath(".//a[contains(@href, '')]")); // Adjust if needed
                String url = link.getAttribute("href");
                ((JavascriptExecutor) driver).executeScript("window.open(arguments[0], '_blank');", url);
            } catch (Exception e) {
                System.out.println("Failed to open job at index " + i);
            }
        }

        // Handle each tab
        List<String> allHandles = new ArrayList<>(driver.getWindowHandles());

        for (String handle : allHandles) {
            driver.switchTo().window(handle);
            try {
                WebDriverWait waitPageLoad = new WebDriverWait(driver, Duration.ofSeconds(1));
                // Wait for the page to load, or some element you'd expect
                waitPageLoad.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));

                // Now explicitly wait for the Apply button
                WebElement applyBtn = null;
                try {
                    applyBtn = waitPageLoad.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[@class='styles_jhc__apply-button-container__5Bqnb']//button[@id='apply-button']")));
                } catch (Exception e) {
                    // If not found within timeout, handle below
                }

                if (applyBtn != null) {
                    // Apply button found: click it
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", applyBtn);
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", applyBtn);
                    System.out.println("Clicked 'Apply' in: " + driver.getTitle());
                    Thread.sleep(2000); // additional wait if needed
                } else {
                    // Apply button not found: close this tab
                    System.out.println("No 'Apply' button found, closing tab: " + driver.getTitle());
                    driver.close();
                }
            } catch (Exception e) {
                System.out.println("Error in tab: " + driver.getTitle() + " - " + e.getMessage());
                driver.close();
            }
        }

        //driver.quit(); // Close all remaining tabs and quit
    }
}