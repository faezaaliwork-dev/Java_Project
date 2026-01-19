package testngpckg;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Task {
	WebDriver driver;

    // 1. Open site
    @BeforeTest
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://santamonicaedu.in/");
        driver.manage().window().maximize();
    }
    @Test
    public void santaMonicaTest() throws IOException, InterruptedException {

        // 2. Verify Logo
        WebElement logo = driver.findElement(By.id("logo-img"));

        if (logo.isDisplayed()) {
            System.out.println("Logo is present");
        } else {
            System.out.println("Logo is missing");
        }

        // 3. Verify Broken Links
      /*  List<WebElement> links = driver.findElements(By.tagName("a"));

        for (WebElement link : links) {
            String url = link.getAttribute("href");

            // Skip invalid links
            if (url == null || url.isEmpty() || url.startsWith("javascript")) {
                continue;
            }

            try {
                URI uri = new URI(url);
                HttpURLConnection con =
                        (HttpURLConnection) uri.toURL().openConnection();

                con.setConnectTimeout(3000);
                con.connect();

                int responseCode = con.getResponseCode();

                if (responseCode == 200) {
                    System.out.println("Valid Link : " + url + " --> " + responseCode);
                } else {
                    System.out.println("Broken Link : " + url + " --> " + responseCode);
                }

            } catch (Exception e) {
                System.out.println("Exception for link : " + url);
            }
        }*/

     // 4. Click Find a Course (JS click – SAFE)
        JavascriptExecutor js = (JavascriptExecutor) driver;

        WebElement course = driver.findElement(By.linkText("Find a Course"));
        js.executeScript("arguments[0].click();", course);

        Thread.sleep(3000);

        // 5. Verify page title (same tab)
        System.out.println("Course Page Title: " + driver.getTitle());


        // 6. Mouse Hover → About Us → Our Profile
        Actions act = new Actions(driver);

        WebElement about = driver.findElement(By.linkText("About Us"));
        act.moveToElement(about).perform();

        Thread.sleep(2000);

        WebElement profile = driver.findElement(By.linkText("Our Profile"));
        profile.click();


        // 7. Scroll down and click Careers
        WebElement careers = driver.findElement(By.linkText("Careers"));
        js.executeScript("arguments[0].scrollIntoView(true);", careers);
        Thread.sleep(1000);
        careers.click();
    }
}