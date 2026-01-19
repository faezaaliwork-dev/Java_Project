package junit;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;


import org.junit.Test;

public class ResponseCodepgm {
	String baseUrl = "https://www.facebook.com/";
	
	@Test
	public void responseCode() throws URISyntaxException,MalformedURLException, IOException{
	URI ob=new URI(baseUrl);
	HttpURLConnection con = (HttpURLConnection)ob.toURL().openConnection();
	int responseCode=con.getResponseCode(); //200
	System.out.println(responseCode);
	
	if(responseCode==200)
	{
		System.out.println("Successful link");
	}
	else if(responseCode==404)
	{
		System.out.println("Broken link");
	}
	else
	{
		System.out.println("Other link");
	}
	
}
}