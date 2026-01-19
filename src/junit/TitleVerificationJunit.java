package junit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class TitleVerificationJunit {
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver(); 
		driver.get("https://www.google.com/"); 
		driver.manage().window().maximize();
	}

	@Test
	public void titleVerification() {
		String actualTitle=driver.getTitle(); 
		String expTitle="Google";
		

		if(expTitle.equals(actualTitle))
		{
			System.out.println("Test Pass");
		}
		else
		{
			System.out.println("Test Fail");
		}
	}
	
	/*@After
	public void tearDown() {
		driver.close();*/
	}
	

