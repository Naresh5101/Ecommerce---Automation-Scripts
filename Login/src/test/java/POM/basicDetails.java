package POM;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;


public class basicDetails {
    private WebDriver driver;
    
    

	
	// Constructor to initialize WebDriver  
    public basicDetails(WebDriver driver) {  
        this.driver = driver;  
         }  
    
    public void BasicDetails() throws InterruptedException {  
        WebElement FirstName= driver.findElement(By.id("firstName"));  
        FirstName.sendKeys("Test");
        WebElement lastName= driver.findElement(By.id("lName"));  
        lastName.sendKeys("AccountOne");
        
        WebElement email= driver.findElement(By.id("email"));  
        email.sendKeys("Tester11@yopmail.com");
        
        WebElement Telephone= driver.findElement(By.xpath("//div[@id='phone']//descendant::input"));  
        Telephone.clear();
        Telephone.sendKeys("+918484210056");
        
        WebElement BloodGroup= driver.findElement(By.id("bloodGroup"));  
        Select select =new Select(BloodGroup);
        select.selectByValue("O+");
        
        WebElement Address= driver.findElement(By.id("address"));  
        Address.sendKeys("new jerssy");
        
        WebElement Country= driver.findElement(By.name("country"));  
        Select Countryselect =new Select(Country);
        Countryselect.selectByValue("United States");
        
        WebElement State= driver.findElement(By.name("state"));  
        Select Stateselect =new Select(State);
        Stateselect.selectByValue("California");
        
        WebElement City=driver.findElement(By.id("city"));
        City.sendKeys("Texas");
        
        WebElement PostalCode=driver.findElement(By.id("postalCode"));
        PostalCode.sendKeys("785478");
        
         WebElement gender=driver.findElement(By.id("male"));
         gender.click();
         
         Thread.sleep(3000);
         
         JavascriptExecutor js = (JavascriptExecutor) driver;
         js.executeScript("arguments[0].scrollIntoView(true);",gender);
         
         //selcet dob
         
 		driver.findElement(By.xpath("//input[@placeholder='mm/dd/yyyy']")).click();

         WebElement yearDropdown = driver.findElement(By.xpath("//select[@class='react-datepicker__year-select']"));
 		Select dropdown= new Select(yearDropdown);
 		dropdown.selectByValue("2000");
 		
 		WebElement MonthDropdown = driver.findElement(By.xpath("//select[@class='react-datepicker__month-select']"));
 		Select Mnthdropdown= new Select(MonthDropdown);
 		Mnthdropdown.selectByValue("6");
 		
 		
 	      List<WebElement>  DateList = driver.findElements(By.xpath("//div[@class='react-datepicker__month']"));
 	      
 	      
 	        
 	      
 	      for( WebElement Date :DateList) {
 	    	 if( Date.getText().equals("6"));
 	    	 //System.out.println(Date.getText());
 	    	  Date.click();
 	    	  break;
 	    	  
 	     }
 	      
 	      WebElement ethancity=driver.findElement(By.id("ethnicity"));
 	      Select SelectEthancity = new Select(ethancity);
 	      SelectEthancity.selectByVisibleText("Asian");
 	      
 	      
 	     WebElement Relationship=driver.findElement(By.id("relationalStatus"));
	      Select SelectRelationship = new Select(Relationship);
	      SelectRelationship.selectByVisibleText("Dating");
	      
	      
	      WebElement agree= driver.findElement(By.id("agreeToGuardian"));
	      agree.click();
	      
	      
 	      
 	      
  

        
        
        
        
        
        
        
        
        
        
    }  

}
