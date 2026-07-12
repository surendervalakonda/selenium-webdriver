package Day6_WebDriverCommands;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetWindowHandle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://omayo.blogspot.com/");
		
		driver.manage().window().maximize();
		
		// getWindowHanle command can be used to get the window id/handle
	String primarywindowhandle = 	driver.getWindowHandle();
	
	driver.findElement(By.linkText("Open a popup window")).click();
	
	Set<String> windows = driver.getWindowHandles();
	
	//Iterator<String> itr = new 
	
	
		
	}

}
