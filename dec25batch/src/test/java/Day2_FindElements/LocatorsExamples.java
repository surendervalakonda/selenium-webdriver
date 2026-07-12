package Day2_FindElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsExamples {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		WebDriver driver = new ChromeDriver();
		
		// Open the Application 
		
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		
		// 
		
		driver.findElement(By.id("prompt")).click();
		
		Thread.sleep(5000);
		
		driver.quit();

	}

}
