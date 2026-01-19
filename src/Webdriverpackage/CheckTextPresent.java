package Webdriverpackage;

import org.openqa.selenium.chrome.ChromeDriver;

public class CheckTextPresent {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();  
		driver.get("https://www.google.com/"); 
		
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

}
