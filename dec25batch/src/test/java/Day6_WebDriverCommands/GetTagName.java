package Day6_WebDriverCommands;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTagName {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.amazon.in/");
		
		Thread.sleep(5000);
		
		
		String tagname = driver.findElement(By.cssSelector("#nav-logo-sprites")).getTagName();
		
		System.out.println("Tag name of the webelement is : "+tagname);
		
		// getSize() command can be used to get the height and width of the webelement
		Dimension d = driver.findElement(By.cssSelector("#nav-logo-sprites")).getSize();
		
		System.out.println("Height of the webelemet is :"+d.height);
		System.out.println("Width of the webelement is : "+d.width);
		
		// getLocation() command can be used to get the location x and y coordinates of the webelement on the webpage
		
		Point p = driver.findElement(By.id("nav-logo-sprites")).getLocation();
		System.out.println("X coordinate of the webelement is :"+p.x);
		
		System.out.println("Y Coordinate of the webelement is :"+p.y);
		
		
		
		driver.quit();
		
		

	}

}
