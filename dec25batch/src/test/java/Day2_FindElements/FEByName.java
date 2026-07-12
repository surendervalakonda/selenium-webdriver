package Day2_FindElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FEByName {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.manage().window().maximize();
		
		Thread.sleep(5000);
		
		// Enter username Admin
		driver.findElement(By.name("username")).sendKeys("Admin");
		
		// Enter password value
		driver.findElement(By.name("password")).sendKeys("admin123");
		
		// click on Login Button
		//driver.findElement(By.className("oxd-button oxd-button--medium oxd-button--main orangehrm-login-button")).click();
		driver.findElement(By.className("orangehrm-login-button")).click();

			driver.close();
	}

}
