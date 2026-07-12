package Day10_WebDriverWait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWaitCmd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		WebDriver driver = new ChromeDriver();
		//Explicit Wait Declaration
		
		WebDriverWait mywait = new WebDriverWait(driver,Duration.ofSeconds(30));
		
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		//mywait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username"))).sendKeys("Admin");
		// polling will be done for every 500ms
		WebElement txtusername = mywait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
		
		txtusername.sendKeys("Admin");
		
		//driver.findElement(By.name("username")).sendKeys("Admin");
		
		driver.findElement(By.name("password")).sendKeys("admin123");
		
		driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']")).click();
			
		driver.quit();

	}

}
