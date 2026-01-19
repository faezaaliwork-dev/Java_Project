package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class IdLocatorPgm {
ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver(); 
		driver.get("https://www.facebook.com/"); 
		driver.manage().window().maximize();
     }
    @Test
    public void loginValidation() {
    	//sendKeys method : used to type/enter values to input
    	driver.findElement(By.id("email")).sendKeys("aishuharshal16@gmail.com");
    	driver.findElement(By.id("pass")).sendKeys("aisha@1999");
    	driver.findElement(By.name("login")).click();
    }
}
