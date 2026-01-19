package testngpckg;


import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGDemo {

	
	@BeforeTest
	public void setUp() {
		System.out.println("Browser opening");
	}
	
	@BeforeMethod
	public void urlOpening() {
		System.out.println("Url loading");
	}
	
	@Test(enabled = true, groups = {"smoke" , "sanity"})  //if false test not run
	public void test1() {
		System.out.println("Test 1");
	}
	@Test(priority = 1, invocationCount = 3)
	public void test2() {
		System.out.println("Test 2");
	}
	@Test(priority = 0, groups = "smoke")
	public void test3() {
		System.out.println("Test 3");
	}
	@Test(dependsOnMethods = {"test1"}, groups = "sanity")
	public void test4() {
		System.out.println("Test 4");
	}
	
	@AfterMethod()
	public void afterMethod() {
		System.out.println("Report generation");
	}
	
	@AfterTest()
	public void tearDown() {
		System.out.println("Browser closing");
	}




}
