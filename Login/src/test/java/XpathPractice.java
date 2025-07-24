import java.time.Duration;
import org.openqa.selenium.support.ui.Select; 
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathPractice {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://selectorshub.com/xpath-practice-page/");
		//WebElement email = driver.findElement(By.xpath("//input[contains(@id,'shub')]"));
		WebElement email = driver.findElement(By.name("email"));
		email.sendKeys("Nareshtest@gmail.com");
		
		
		//Using select class
		//driver.findElement(By.xpath("//"))
		Thread.sleep(3000);
		WebElement dropdown=driver.findElement(By.xpath("//select[@id='cars']"));
		Select drop1 = new Select(dropdown);  
		drop1.selectByValue("audi");
		Thread.sleep(2000);
		
        WebElement elementToScrollTo = driver.findElement(By.xpath("//input[@name='the_date']")); // Update as needed  
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", elementToScrollTo);  
        
        Thread.sleep(1000);
		elementToScrollTo.sendKeys("11-04-2025");
		
		 WebElement elementToScrollTo1 = driver.findElement(By.xpath("//h3[text()='Food Time']")); 
		 Thread.sleep(2000);// Update as needed  
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", elementToScrollTo1); 
	        Thread.sleep(3000);
			driver.findElement(By.xpath("//input[contains(@id,'ohrmList_chkSelectRecord_25')]")).click();

		
		//driver.quit();
		
		
		
	
		
		
		
		

	}

}
