package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativeXpathpgm {
ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver(); 
		driver.get("https://www.facebook.com/"); 
		driver.manage().window().maximize();
     }
    @Test
    public void loginValidation() {
    	WebElement userName =driver.findElement(By.xpath("//input[@name='email']"));
    	userName.sendKeys("aishuharshal16@gmail.com");
    	WebElement password =driver.findElement(By.xpath("//input[@name='pass']"));
    	password.sendKeys("Aisha@1999");
    	WebElement logbtn =driver.findElement(By.xpath("//button[@name='login']"));
    	logbtn.click();
    }
}
