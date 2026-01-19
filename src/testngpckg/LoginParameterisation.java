package testngpckg;


import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class LoginParameterisation {
ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver(); 
		driver.get("https://www.facebook.com/"); 
		driver.manage().window().maximize();
}
	
	@Parameters({"username","password"})
	@Test
	public void loginMethod(String un, String pw) {
		driver.findElement(By.name("email")).sendKeys(un);
		driver.findElement(By.name("pass")).sendKeys(pw);
		driver.findElement(By.name("login")).click();
			
	}
}
