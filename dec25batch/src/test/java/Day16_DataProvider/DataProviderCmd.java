package Day16_DataProvider;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderCmd {
	
	WebDriver driver;
	WebDriverWait mywait;
	
	@BeforeClass
	public void setup() {
		
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		
		driver = new ChromeDriver(options);
		
		
		mywait = new WebDriverWait(driver, Duration.ofSeconds(30));
		
	}
	
	@Test(dataProvider="dp")
	public void VerifyLogin(String username,String password) {
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index");
		mywait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username"))).sendKeys(username);
		mywait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password"))).sendKeys(password);
		System.out.println("Username value is :"+username);
		System.out.println("Password value is :"+password);
		try {
		driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']")).click();
		
		String ExpMsg = "Dashboard";
		String MsgDashboard = mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[@class='oxd-text oxd-text--h6 oxd-topbar-header-breadcrumb-module']"))).getText();
		Assert.assertEquals(MsgDashboard, ExpMsg);
		} catch(TimeoutException e) {
			String expError = "Invalid credentials";
			String errorMsg = mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[@class='oxd-text oxd-text--p oxd-alert-content-text']"))).getText();
			Assert.assertEquals(errorMsg, expError);
		}
		
	}
	
	
	@DataProvider(name="dp")
	public Object[][] LoginData() {
		Object data[][] = {
				{"test123.com","test123"},
				{" user","uusse"},
				{"Admin","admin123"}
			
		};
		
		return data;
	}
	
	@AfterClass
	public void tear_down() {
		driver.quit();
	}
	
	
	

}
