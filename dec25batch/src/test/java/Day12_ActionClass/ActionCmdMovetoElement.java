package Day12_ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionCmdMovetoElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		Actions action = new Actions(driver);
		
		// open the application
		
		driver.get("https://omayo.blogspot.com/");
		
		// locate the webelement on which you want to perform mouse hover
		WebElement element = driver.findElement(By.id("blogsmenu"));
		
		// moveToElement (simulate mouse hover) 
		action.moveToElement(element).perform();

	}

}
