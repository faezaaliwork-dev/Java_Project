package testngpckg;

import java.util.ArrayList;

import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class WindowHandlesPgm {
ChromeDriver driver;

@BeforeTest
public void setUp() {
	driver=new ChromeDriver(); 
	driver.get("https://www.google.com/"); 
	driver.manage().window().maximize();
}
@Test
public void windowHandle() {
	System.out.println("Title of google: "+driver.getTitle());
	
	driver.switchTo().newWindow(WindowType.TAB);
	driver.get("https://www.facebook.com/");
	
	driver.switchTo().newWindow(WindowType.TAB);
	driver.get("https://www.ebay.com/");
	System.out.println("Title of ebay: "+driver.getTitle());
	
	ArrayList<String> windowDetails=new ArrayList<> (driver.getWindowHandles());
	driver.switchTo().window(windowDetails.get(1));
	System.out.println("Title of facebook: "+driver.getTitle());
	
}
}
