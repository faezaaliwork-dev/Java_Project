package testngpckg;

import java.io.FileInputStream;

import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DataDrvnKerProp {
	ChromeDriver driver;

	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver(); 
		driver.get("https://keralaproperty.in/"); 
		driver.manage().window().maximize();
	}
	@Test
	public void dataDrvn() throws IOException, InterruptedException
	{
		WebElement loginbtn=driver.findElement(By.xpath("/html/body/header/div[1]/div/a[1]"));
		loginbtn.click();
		
		FileInputStream file=new FileInputStream("C:\\Users\\HP\\Desktop\\SOFTWARE TESTING\\Book1.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(file);
		XSSFSheet sh=wb.getSheet("Sheet2");
		int rowCount=sh.getLastRowNum();
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,1000)");
		
		for(int i=1;i<=rowCount;i++)
		{
			String username=sh.getRow(i).getCell(0).getStringCellValue();
			String password=sh.getRow(i).getCell(1).getStringCellValue();
			driver.findElement(By.name("ulogin")).clear();
			driver.findElement(By.name("ulogin")).sendKeys(username);
			driver.findElement(By.name("upass")).clear();
			driver.findElement(By.name("upass")).sendKeys(password);
			driver.findElement(By.id("sub_logbtn")).click();
			Thread.sleep(2000);
		}
	}
	
}
