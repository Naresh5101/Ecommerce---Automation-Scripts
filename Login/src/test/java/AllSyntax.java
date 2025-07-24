import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AllSyntax {

	public static void main(String[] args) {
		
        WebDriver driver = new ChromeDriver();		
		//Handle Alert / Popup
		Alert alert= driver.switchTo().alert();
		alert.accept();// or dismiss();
		
		//Handle frames
		
		driver.switchTo().frame(driver.findElement(By.id("id")));
		driver.switchTo().defaultContent();
		
		//Keyboard Actions
		Actions actions=new Actions(driver);
		actions.doubleClick().perform();
		
		

	}

}
