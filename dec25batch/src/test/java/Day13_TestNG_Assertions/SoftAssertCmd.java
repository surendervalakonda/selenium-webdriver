package Day13_TestNG_Assertions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertCmd {
	
	@Test
	public void VerifyOmayoWebElements() {
		
		WebDriver driver = new ChromeDriver();
		
		// open the application
		driver.get("https://omayo.blogspot.com/");
		
		SoftAssert soft = new SoftAssert();
		
		// Location the button (Enabled)
		WebElement bt2Enabled = driver.findElement(By.id("but2"));
		boolean bt2isenabled = bt2Enabled.isEnabled();
		//Assert.assertTrue(bt2isenabled);
		soft.assertTrue(bt2isenabled);
		
		WebElement btn1disabled = driver.findElement(By.id("but1"));
		boolean btn1isdisabled = btn1disabled.isEnabled();
		
		//Assert.assertFalse(btn1isdisabled); // Hard Assert
		soft.assertFalse(btn1isdisabled); //soft Assert
		
		soft.assertAll();
		
	}

}
