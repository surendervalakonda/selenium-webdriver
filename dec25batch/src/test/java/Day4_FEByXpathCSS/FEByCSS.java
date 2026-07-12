package Day4_FEByXpathCSS;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FEByCSS {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		// open the application URL
		
		driver.get("https://demoblaze.com/index.html");
		
		
		// click on login link
		
		//driver.findElement(By.id("login2")).click();
		
		driver.findElement(By.cssSelector("#login2")).click();
		
		// Enter username
		
		driver.findElement(By.id("loginusername")).sendKeys("vesk1");
		
		// Enter password
		
		driver.findElement(By.id("loginpassword")).sendKeys("test123");
		
		
		// Click on Login button
		
		// syntax for xpath building
		//  -- xpath = "//button[@class='btn btn-primary']"
		
		//driver.findElement(By.xpath("//button[@class='btn btn-primary'][@onclick='logIn()']")).click();
		
		driver.findElement(By.cssSelector("button[class='btn btn-primary'][onclick='logIn()'")).click();
		
		Thread.sleep(5000);
		
		String loggedinuser = driver.findElement(By.id("nameofuser")).getText();
		
		System.out.println("Logged in Username is : "+loggedinuser);
		
		

	}

}
