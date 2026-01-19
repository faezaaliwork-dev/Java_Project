package junit;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AllLinkRespnseCode {
ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver(); 
		driver.get("https://www.facebook.com/"); 
		driver.manage().window().maximize();
}
    @Test
    public void linkValidation() throws URISyntaxException, MalformedURLException, IOException {
    	List<WebElement> li = driver.findElements(By.tagName("a"));  //all link details
        
        
        for (WebElement linkdtls : li) {
        	String link = linkdtls.getAttribute("href");
        	Verify(link);
            }
    }
        private void Verify(String link) throws URISyntaxException, MalformedURLException, IOException  {
    		try {
    		URI ob=new URI(link);
    		HttpURLConnection con = (HttpURLConnection)ob.toURL().openConnection();
    		if(con.getResponseCode()==200)
    		{
    			System.out.println("Successful link -------> " + link);
    		}
    		else if(con.getResponseCode()==404)
    		{
    			System.out.println("Broken link -------> " + link);
    		}
    		else
    		{
    			System.out.println("Other links -------> " + link);
    		}
    		
    		 }	
        	catch(Exception e)
    		{
        		System.out.println(e.getMessage());
    		}
       }	
        	
        	
     }
	

