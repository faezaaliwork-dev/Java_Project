package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class KeralaProLocatorPgm {
ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver(); 
		driver.get("https://keralaproperty.in/"); 
		driver.manage().window().maximize();
     }
    @Test
    public void loginValidation() {
    	driver.get("https://keralaproperty.in/member/login/");
    	driver.findElement(By.id("ulogin")).sendKeys("Faezaali");
    	driver.findElement(By.id("upass")).sendKeys("Faeza@1998");
    	driver.findElement(By.id("sub_logbtn")).click();
    }
}
