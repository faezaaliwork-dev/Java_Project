package Webdriverpackage;

import org.openqa.selenium.chrome.ChromeDriver;

public class TitleVerification {

	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();  
		driver.get("https://www.google.com/"); 
		String expTitle="Google";
		String actualTitle=driver.getTitle(); //to get title of web page
		
		if(expTitle.equals(actualTitle))
		{
			System.out.println("Test Pass");
		}
		else
		{
			System.out.println("Test Fail");
		}
		
		//driver.close(); //used to close the current window
		//driver.quit();  //used to close entire browser or all windows
	
	
	
	}

}
