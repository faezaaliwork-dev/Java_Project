package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Radiobuttonpgm {
ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver(); 
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details"); 
		driver.manage().window().maximize();
}
	@Test
	public void radioButton()
	{
		WebElement male =driver.findElement(By.xpath("//input[@value='m']"));
		//WebElement female =driver.findElement(By.xpath("//input[@value='f']"));
	   if(male.isSelected())
	   {
		   System.out.println("Button is selected");
	   }
	   else
	   {
		   System.out.println("Button is not selected");   
	   }
	
	}	
}