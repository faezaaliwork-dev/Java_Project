package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RediffCheckAvailability {
ChromeDriver driver;
  
          @Before
          public void setUp() {
        	  driver=new ChromeDriver(); 
      		driver.get("https://register.rediff.com/register/register.php?FormName=user_details"); 
      		driver.manage().window().maximize();
          }

	
	@Test
    public void printCheckAvailabilityText() {
    	WebElement checkBtn =driver.findElement(By.xpath("//input[@value='Check availability']"));
    	String text = checkBtn.getAttribute("value");
    	System.out.println(text);
    }
}
