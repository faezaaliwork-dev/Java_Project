package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alertpgm {
ChromeDriver driver;

	//Alert interface- web based/App based pop ups
	@Before
	public void setUp() {
		driver=new ChromeDriver(); 
		driver.get("file:///C:/Users/HP/Desktop/SOFTWARE%20TESTING/selenium/webpage.html"); 
	}
	@Test
	public void alertHandling()
	{
		WebElement displayBtn =driver.findElement(By.xpath("html/body/input[1]"));
		displayBtn.click();  //alert interface
		Alert a=driver.switchTo().alert();
		System.out.println(a.getText());
		a.accept();  // to accept alerts
		//a.dismiss(); //to cancel alerts
		WebElement fName =driver.findElement(By.xpath("html/body/input[2]"));
		fName.sendKeys("Faeza");
		WebElement lName =driver.findElement(By.xpath("html/body/input[3]"));
		lName.sendKeys("Ali");
		WebElement submitBtn =driver.findElement(By.xpath("html/body/input[4]"));
		submitBtn.click();
	}
}
