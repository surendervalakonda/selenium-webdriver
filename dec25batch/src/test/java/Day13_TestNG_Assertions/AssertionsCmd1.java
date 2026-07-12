package Day13_TestNG_Assertions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionsCmd1 {
	
	
	// Test case 1 - Verify Title
	
	// Test Case 2 - Verify the URL
	@Test(priority=1)
	public void VerifyTitle() {
		
		WebDriver driver = new ChromeDriver();
		
		// open the paplication
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		String actualTitle = driver.getTitle();
		String expTitle = "OrangeHRM";
		
		Assert.assertEquals(actualTitle, expTitle);
		
		driver.quit();
		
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
		
		driver.quit();
		
	}

}
