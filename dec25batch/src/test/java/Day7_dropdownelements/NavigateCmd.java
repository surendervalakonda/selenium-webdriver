package Day7_dropdownelements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateCmd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.navigate().to("https://www.amazon.in/");
		
		
		driver.findElement(By.xpath("//img[@alt='Up to 45% off | Laptops']")).click();
		
		driver.findElement(By.xpath("//img[@alt='sign-in']")).isDisplayed();
		
		// Navigate back to the previous page
		driver.navigate().back();
		
		// move the one step forward in the browser window
		driver.navigate().forward();
		
		// refresh the browser window
		driver.navigate().refresh();
		
		driver.quit();
	}

}
