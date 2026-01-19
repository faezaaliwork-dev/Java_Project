package testngpckg;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MouseActionspgm {
	WebDriver driver;
	
	 @BeforeTest
	    public void setUp() {
		 driver=new ChromeDriver(); 
			driver.get("https://demo.guru99.com/test/simple_context_menu.html"); 
			driver.manage().window().maximize();
}
	 @Test 
	 public void mouseActions() throws InterruptedException {
		 WebElement rightClick =driver.findElement(By.xpath("/html/body/span"));
		 WebElement dblClick =driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
		 Actions act=new Actions(driver);
		 act.contextClick(rightClick).perform();
		 WebElement editOpt =driver.findElement(By.xpath("/html/body/ul/li[1]"));
		 editOpt.click();
		 Alert a=driver.switchTo().alert();
		 a.accept();
		 Thread.sleep(3000);
		 act.doubleClick(dblClick).perform();
		 Alert a2=driver.switchTo().alert();
		 String alertTxt=a2.getText();
		 System.out.println(alertTxt);
		 a.accept();
		 
	
	 
	 }
}