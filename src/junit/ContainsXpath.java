package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ContainsXpath {
ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver(); 
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details"); 
		driver.manage().window().maximize();
}
    @Test
    public void containsMethod() {
    	//Xpath using contains() method
    	WebElement fullName=driver.findElement(By.xpath("//*[contains(@name,'name')]"));
    	fullName.sendKeys("Faeza Ali");
    	WebElement chooseId=driver.findElement(By.xpath("//*[contains(@name,'login')]"));
    	chooseId.sendKeys("abc123");
    }
}
