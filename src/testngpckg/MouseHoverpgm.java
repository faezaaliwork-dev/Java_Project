package testngpckg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MouseHoverpgm {
	WebDriver driver;
	
	@BeforeTest
	public void setUp() {
		 driver=new ChromeDriver(); 
			driver.get("https://www.ebay.com/"); 
			driver.manage().window().maximize();
}
	@Test
	public void mouseHoverpgm() throws  InterruptedException{
		 WebElement electronics =driver.findElement(By.xpath("//div[@id='vl-flyout-nav']/ul/li[3]/a"));
		 WebElement smartphones =driver.findElement(By.xpath("//div[@id='vl-flyout-nav']/ul/li[3]/div[2]/div[1]/nav/ul/li[1]/a"));
		
		 Actions act=new Actions(driver);
		
		 act.moveToElement(electronics).perform();
		 Thread.sleep(3000);
		 smartphones.click();
		 
	}
	
}
