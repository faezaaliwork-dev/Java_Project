package junit;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkCountpgm {
ChromeDriver driver;
	
	@Before
	public void setUp() throws InterruptedException {
		driver=new ChromeDriver(); 
		driver.get("https://www.amazon.in/"); 
		Thread.sleep(5000);
		driver.manage().window().maximize();
}
    @Test
    public void loginValidation() {
    	List<WebElement> li=driver.findElements(By.tagName("a"));  //tagname, findelements
    	int linkCount=li.size();
    	System.out.println(linkCount);
    	
    	for(WebElement linkdtls:li)
    	{
    		String link=linkdtls.getAttribute("href");
    		String linkText=linkdtls.getText();
    		System.out.println(linkText+"--------------> "+link);
    	}
    }
}
