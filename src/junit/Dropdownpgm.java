package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdownpgm {
ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver(); 
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details"); 
	}
	@Test
	public void dropdownHandling() {
		WebElement dayDtls =driver.findElement(By.xpath(" //*[contains(@name,'DOB_Day')]"));
		Select day=new Select(dayDtls);
		//day.deselectByVisibleText("24");
		day.selectByValue("24");
		
		WebElement monthDtls =driver.findElement(By.xpath(" //*[contains(@name,'DOB_Month')]"));
		Select month=new Select(monthDtls);
		month.selectByValue("09");
		
		WebElement yearDtls =driver.findElement(By.xpath(" //*[contains(@name,'DOB_Year')]"));
		Select year=new Select(yearDtls);
		year.selectByValue("1998");
		
		
		
		
}
}