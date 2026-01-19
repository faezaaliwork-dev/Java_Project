package testngpckg;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Task1 {
	WebDriver driver;
	
	// 1. Open site
	
		@BeforeTest
		public void setUp()
		{
			driver=new ChromeDriver();
			driver.get("https://santamonicaedu.in/");
			driver.manage().window().maximize();
			
		}
		
		@Test
		public void santaMonica() throws  IOException, URISyntaxException, InterruptedException{
		// 2. Verify Logo
		 
		 
			WebElement logo=driver.findElement(By.xpath("//img[@id='logo-img']"));
			 if (logo.isDisplayed()) 
		      {
		          System.out.println("Logo is present");
		      } 
		      else 
		      {
		          System.out.println("Logo is missing");
		      }
		     
			// 3. Verify broken links
			/* List<WebElement> li = driver.findElements(By.tagName("a"));
			 for (WebElement link : li) {
		            String url = link.getAttribute("href");
		            
		            if(url==null || url.isEmpty() || url.startsWith("javascript")) {
		            	continue;            //skip invalid links
		            }
		            
		            URI ob=new URI (url);
		        	HttpURLConnection con = (HttpURLConnection)ob.toURL().openConnection();
		            int responseCode=con.getResponseCode();
		            System.out.println(responseCode);
		            
		             if(responseCode==200)
		             {
		            	 System.out.println("Successful link:" + url + " --> " + responseCode);
		             }
		             else {
		            	 System.out.println("broken or other link:" + url + " --> " + responseCode);
		             }
			 }
		             */
			 

			   // 4. Click Find a Course 
		
			    String parentWindow = driver.getWindowHandle();
				WebElement course=driver.findElement(By.xpath("//*[@id=\"menu-item-1128\"]/a"));
				 course.click();
				 Thread.sleep(2000);
				 
				//5. Switch to next tab & verify title
				 
				 Set<String> allWindows = driver.getWindowHandles();
			        for (String handle : allWindows) {
			        	if(!handle.equals(parentWindow)) {
			                driver.switchTo().window(handle);
			                System.out.println("New Tab Title: " + driver.getTitle());
			                
			       // 6. Close new tab
			           driver.close();
			                
			            }
			        }
			    
			        // Switch back to main page
			        driver.switchTo().window(parentWindow);

	           	// 7. Mouse hover → About Us → Our Profile
		
				 WebElement about=driver.findElement(By.xpath("//*[@id=\"menu-item-53\"]/a"));
				 WebElement profile=driver.findElement(By.xpath("//*[@id=\"menu-item-82\"]/a"));
				 
				 Actions act = new Actions(driver);

			        act.moveToElement(about).perform();

			        profile.click();   
		
		      // 8. Scroll down and click Careers
		 
		JavascriptExecutor js = (JavascriptExecutor) driver;  //scroll down
        js.executeScript("window.scrollBy(0,1000)");
        WebElement careers=driver.findElement(By.xpath("//*[@id=\"menu-item-1797\"]/a"));
        careers.click(); 


		 }
	
		}


