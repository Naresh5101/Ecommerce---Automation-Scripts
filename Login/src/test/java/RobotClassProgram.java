import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RobotClassProgram {

	public static void main(String[] args) throws AWTException {
		// TODO Auto-generated method stub
		
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://staging.phenowise.com/home");
		 WebElement EmailLoc=driver.findElement(By.xpath("//input[@id='email-address']"));
		 EmailLoc.click();
		 
		 Robot robot=new Robot();
		 robot.keyPress(KeyEvent.VK_N);
		 robot.keyPress(KeyEvent.VK_N);

	}

}
