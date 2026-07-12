package Day13_TestNG_Assertions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionsCmd {
	
	
	@Test
	public void VerifyTitle() {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		String actualTitle = driver.getTitle();
		String expTitle = "OrangeHRM";
		
		Assert.assertEquals(actualTitle,expTitle);
		
	}

}
