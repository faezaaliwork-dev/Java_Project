package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckTextPresent {
ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver(); 
		driver.get("https://www.google.com/"); 
		driver.manage().window().maximize();
       }
	@Test
	public void pageContent() {
        String pageContent = driver.getPageSource();
		
		if(pageContent.contains("Gmail"))
		{
			System.out.println("Text is present");
		}
		else
		{
			System.out.println("Text is missing");
		}
	}
	
	/*@After
	public void tearDown() {
		driver.close();*/
	}
