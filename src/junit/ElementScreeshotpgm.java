package junit;

import java.io.File;
import java.io.IOException;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ElementScreeshotpgm {
ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver(); 
		driver.get("file:///C:/Users/HP/Desktop/SOFTWARE%20TESTING/selenium/webpage.html"); 
		driver.manage().window().maximize();
}
	@Test
	public void screenShotmethod() throws IOException{
		WebElement button =driver.findElement(By.xpath("html/body/input[1]"));
		File btns=button.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(btns, new File("./Screenshot/screenshot1.png"));
		
	}
}
