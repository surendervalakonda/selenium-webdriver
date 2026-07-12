package Day7_dropdownelements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateToCmds {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		// Open the application URL using the navigate().to() command to have the browser history
		
		driver.navigate().to("https://www.amazon.in/");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//img[@alt='Up to 45% off | Laptops']")).click();
		
		Thread.sleep(5000);
		driver.findElement(By.xpath("//img[@alt='sign-in']")).isDisplayed();
		
		// browser back
		driver.navigate().back();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//img[@alt='Up to 45% off | Laptops']"));
		// browser forward
		driver.navigate().forward();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//img[@alt='sign-in']")).isDisplayed();
		
		//refresh the browser
		
		driver.navigate().refresh();

	}

}
