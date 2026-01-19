package testngpckg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DragandDroppgm {
	WebDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver(); 
		driver.get("https://demo.guru99.com/test/drag_drop.html"); 
		driver.manage().window().maximize();
	}
	@Test
	public void mouseActions() {
		 WebElement Bank =driver.findElement(By.xpath("//*[@id=\"credit2\"]/a"));
		 WebElement debitAccount =driver.findElement(By.xpath("//*[@id=\"shoppingCart1\"]/h3"));
		
		 Actions act=new Actions(driver);
		 act.dragAndDrop(Bank, debitAccount).perform();
		 
		 WebElement debitAmount =driver.findElement(By.xpath("//*[@id=\"shoppingCart4\"]/h3"));
		 WebElement debitAmountDrop =driver.findElement(By.xpath("//*[@id=\"fourth\"]/a"));
		 
		 act.dragAndDrop(debitAmount, debitAmountDrop).perform();
		 
		 WebElement sales =driver.findElement(By.xpath("//*[@id=\"credit1\"]/a"));
		 WebElement creditAccount =driver.findElement(By.xpath("//*[@id=\"shoppingCart3\"]/h3"));
		 
		 act.dragAndDrop(sales, creditAccount).perform();
		 
		 WebElement creditAmount =driver.findElement(By.xpath("//*[@id=\"shoppingCart4\"]/h3"));
		 WebElement creditAmountDrop =driver.findElement(By.xpath("//*[@id=\"fourth\"]/a"));
		 
		 act.dragAndDrop(creditAmount, creditAmountDrop).perform();
		 
		 WebElement perfectBtn =driver.findElement(By.xpath("//*[@id=\"equal\"]/a"));
		 String buttonText = perfectBtn.getText();
		 
		 System.out.println("Button Text-perfect! " + buttonText);
		 
	}
}
