package testngpckg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TrivagoDatePicker {
	ChromeDriver driver;
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://www.trivago.in/");
		driver.manage().window().maximize();
	}
	@Test
	public void datePicker()
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div/div/fieldset/button/span/span[2]/span[2]")).click();
		datePickMethod("February 2026","25","March 2026","5");
	}
	private void datePickMethod(String chkinMonth, String chkinDate,String chkoutMonth,String chkoutDate) {
		while(true)
		{
			String inMonth=driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div/div[2]/div/div/div/div/div/div/h3")).getText();
			//System.out.println(month);
			if(inMonth.equals(chkinMonth))
			{
				break;
			}
			else
			{
				driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div/div[2]/div/div/div/div[1]/button[2]/span")).click();
			}
		
		}
		List<WebElement> dates=driver.findElements(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div/div[2]/div/div/div/div[1]/div/div[1]/div[2]/button/time"));
		for(WebElement d:dates)
		{
			String dateText=d.getText();
			if(dateText.equals(chkinDate))
			{
				d.click();
				break;
			}
		}
		while(true)
		{
			String outMonth=driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div/div[2]/div/div/div/div/div/div/h3")).getText();
			if(outMonth.equals(chkoutMonth))
			{
				break;
			}
			else
			{
				driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div/div[2]/div/div/div/div[1]/button[2]/span")).click();
			}
		}
		List<WebElement> dates1=driver.findElements(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div/div[2]/div/div/div/div[1]/div/div[1]/div[2]/button/time"));
		for(WebElement d:dates1)
		{
			String dateText=d.getText();
			if(dateText.equals(chkoutDate))
			{
				d.click();
				break;
			}
		}
		
	}

}

