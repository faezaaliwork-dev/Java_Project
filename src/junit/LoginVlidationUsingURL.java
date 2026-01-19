package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginVlidationUsingURL {
ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver(); 
		driver.get("https://keralaproperty.in/member/login/success");
		driver.manage().window().maximize();
}
	@Test
	public void loginValidation() throws InterruptedException {
		WebElement userName =driver.findElement(By.xpath("//input[@name='ulogin']"));
    	userName.sendKeys("faezaali46@gmail.com");
    	WebElement password =driver.findElement(By.xpath("//input[@name='upass']"));
    	password.sendKeys("Faeza@123");
    	WebElement sbmtbtn =driver.findElement(By.xpath("//input[@id='sub_logbtn']"));
    	sbmtbtn.click();
    	
    	Thread.sleep(3000);
    	
    	String expectedUrl="https://keralaproperty.in/member/myhome/";
    	String actualUrl=driver.getCurrentUrl();
    	
    	if(expectedUrl.equals(actualUrl))
    	{
    		System.out.println("login successful");
    	}
    	else
    	{
    		System.out.println("login failed");
    	}
	}
}