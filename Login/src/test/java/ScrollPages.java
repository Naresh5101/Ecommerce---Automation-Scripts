import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.sun.java.swing.plaf.windows.resources.windows;
import com.sun.jdi.connect.Connector.Argument;

public class ScrollPages {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/shop/men");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Scroll specfic element
		/*
		 * WebElement scrollSpecificElement =driver.findElement(By.xpath(
		 * "//img[contains(@src,'1dce9c3e-77fa-48f1-85a3-d3c136c1d73e1598892377652-USPA.jpg')]"
		 * )); ((JavascriptExecutor)
		 * driver).executeScript("arguments[0].scrollIntoView(true);",
		 * scrollSpecificElement); // ((JavascriptExecutor)
		 * driver).executeScript("arguments[0].scrollIntoView(true);",
		 * scrollSpecificElement); scrollSpecificElement.click(); Thread.sleep(3000);
		 */

		// Scroll for some amount of pixels
		/*((JavascriptExecutor) driver).executeScript("window.scrollBy(0,500)");// scroll down
		Thread.sleep(3000);
		((JavascriptExecutor) driver).executeScript("window.scrollBy(0,-200)");// scroll up
		Thread.sleep(3000);*/

		
		
		//Scroll Bottom of the page
       JavascriptExecutor js= (JavascriptExecutor) driver;
       js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
       Thread.sleep(3000);
       
       //Top of the page
       
       js.executeScript("window.scrollTo(0,0);");//Top of the page

	}

}
