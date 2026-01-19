package testngpckg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FileUploadpg {
WebDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver(); 
		driver.get("https://demo.guru99.com/test/upload/"); 
		driver.manage().window().maximize();
	}
	@Test
	public void fileUpload() {
		 WebElement textArea =driver.findElement(By.xpath("//*[@id=\"uploadfile_0\"]"));
		 textArea.sendKeys("C:\\Users\\HP\\Desktop\\SOFTWARE TESTING\\Test Scenarios.docx");
		 WebElement checkBox =driver.findElement(By.xpath("//*[@id=\"terms\"]"));
		 checkBox.click();
		 WebElement submtBtn =driver.findElement(By.xpath("//*[@id=\"submitbutton\"]"));
		 submtBtn.click();
		 System.out.println(submtBtn.getText());
		 
	}
}
