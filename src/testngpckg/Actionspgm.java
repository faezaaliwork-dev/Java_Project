package testngpckg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Actionspgm {
	WebDriver driver;
	
	 @BeforeTest
	    public void setUp() {
		    driver=new ChromeDriver(); 
			driver.get("https://register.rediff.com/register/register.php?FormName=user_details"); 
			driver.manage().window().maximize();
	 }
	 @Test
	 public void copyPaste() {
		 WebElement fullName =driver.findElement(By.xpath("//input[contains(@name,'name')]"));
		 WebElement chooseId =driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[3]/div/input"));
		 Actions act=new Actions(driver);
		 fullName.sendKeys("Faeza Ali");
		 act.keyDown(fullName, Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL);  //control A keyboard action
		 act.keyDown(fullName, Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL);  //control C
		 act.keyDown(chooseId, Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);  //control v
		 act.perform();
	
	 
	 
	 
	 }



}

