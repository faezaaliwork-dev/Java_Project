package junit;

import java.io.File;
import java.io.IOException;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class PageScreenshotpgm {
ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver(); 
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details"); 
		driver.manage().window().maximize();
}
	@Test
	public void screenShotmethod() throws IOException {
		File s=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s, new File("C:\\Users\\HP\\Desktop\\SOFTWARE TESTING\\selenium\\screenshotrediff.png"));
	}
}