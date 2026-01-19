package testngpckg;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ScrollDownpgm {
WebDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver(); 
		driver.get("https://www.amazon.in/"); 
		driver.manage().window().maximize();
	}
	@Test
	public void scrollDown() throws InterruptedException{
		WebElement contShopng =driver.findElement(By.xpath("/html/body"));
		contShopng.click();
		Thread.sleep(3000);
		
		WebElement mobiles =driver.findElement(By.xpath("//*[@id=\"nav-xshop\"]/ul/li[5]/div/a"));
		mobiles.click();
		Thread.sleep(3000);
		
		JavascriptExecutor js = (JavascriptExecutor) driver;  //scroll down
        js.executeScript("window.scrollBy(0,1000)");
        Thread.sleep(2000);
        
        WebElement firstMobile =driver.findElement(By.xpath("//*[@id=\"anonCarousel1\"]/ol/li[1]/div/div/a/div[1]"));
        firstMobile.click();
        Thread.sleep(2000);
        
        WebElement addtoCart =driver.findElement(By.xpath("//*[@id=\"add-to-cart-button\"]"));
        addtoCart.click();
	}
	
}
