package pkg1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;



public class test2 {
	WebDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		
	}

	@BeforeMethod
	public void urlget()
	{
		driver.get("https://malhaarlabel.com/");
	}
	
	@Test
	public void testlog() throws InterruptedException 
	{
		test1 ob=new  test1(driver);
		ob.Home();
		//ob.products();
		//ob.contact();

}
}


