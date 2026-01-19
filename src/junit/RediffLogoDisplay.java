package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RediffLogoDisplay {
ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver(); 
		driver.get("https://register.rediff.com/"); 
		driver.manage().window().maximize();
}
    @Test
    public void logoTest() {
    	WebElement logo =driver.findElement(By.xpath("html/body/div[1]/div[1]/div[2]/a[1]/img"));
    	if(logo.isDisplayed())
    	{
    		System.out.println("Logo is present");
    	}
    	else
    	{
    		System.out.println("Logo is missing");
    	}
    }
}