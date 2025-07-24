package practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class prog1 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://staging.phenowise.com/auth/signin");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement email = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='email-address']")));
		email.sendKeys("nareshkumar@codenatives.com");
		System.out.println(driver.getTitle());
		;

		List<WebElement> spantag = driver.findElements(By.tagName("span"));
		for (WebElement span : spantag) {
			if (span.getText().equals("Sign Up"))
				span.click();
			
			System.out.println(span.getText());
		}
		System.out.println("signin clicked sucessfully");
	}

}
