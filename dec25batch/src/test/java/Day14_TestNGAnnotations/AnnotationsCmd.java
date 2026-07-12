package Day14_TestNGAnnotations;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AnnotationsCmd {
	
	WebDriver driver;
	
	@BeforeMethod
	public void setup() {
		
		WebDriver driver = new ChromeDriver();
		
		// open the paplication
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		System.out.println("In ... Before Method .. Setup");
		
	}
	
	@Test(priority=1)
public void VerifyTitle() {
		
		
		
		String actualTitle = driver.getTitle();
		String expTitle = "OrangeHRM";
		
		Assert.assertEquals(actualTitle, expTitle);
		System.out.println("Verify Title Test...");
		//driver.quit();
		
	}
	
	@Test(priority=2)
	public void VerifyAppURL() {
		
		
		WebDriver driver = new ChromeDriver();
		
		// open the paplication
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		// get the url of the webpage navigated
		String actualURL = driver.getCurrentUrl();
		String expURL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
		
		Assert.assertEquals(actualURL, expURL);
		//driver.quit();
		
		
	}
	
	@AfterMethod
	public void tearDown() {
		
		//
		
		System.out.println("In After Method ... tearDown");
	}

	
	/*
	  BeforeMethod
	  Test
	  AfterMethod
	  BeforeMethod
	  Test // Method
	  AfterMethod
	  
	 */
}
