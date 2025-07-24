package Nakuri;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Indeed {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.linkedin.com/");
        driver.findElement(By.xpath("//a[normalize-space(text())='Sign in']")).click();
        
        driver.findElement(By.id("username")).sendKeys("nkumartpevr.nk@gmail.com");
        driver.findElement(By.id("password")).sendKeys("Nk@510115114306");
        driver.findElement(By.xpath("//button[normalize-space(text())='Sign in']")).click();
        
        driver.findElement(By.xpath("//span[@title='Jobs']")).click();
        
        
      
        
        driver.findElement(By.xpath("//span[text()='Show all']")).click();
        List<WebElement> easyapplyLoc=driver.findElements(By.xpath("//span[text()='Easy Apply']"));
        System.out.println(easyapplyLoc.size());
        
        
        
        
     

	}

}
