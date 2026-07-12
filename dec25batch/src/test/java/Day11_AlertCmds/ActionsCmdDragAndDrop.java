package Day11_AlertCmds;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsCmdDragAndDrop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		Actions action = new Actions(driver);
		
		// open the application
		driver.get("https://codepen.io/EpsilonDeltaCriterion/pen/jLoPgE");
		
		// switch to frame
		driver.switchTo().frame("result");
		
		// Locate the WebElements for drag and drop
		WebElement source = driver.findElement(By.id("box6")); // locator for the rome
		WebElement target = driver.findElement(By.id("box106")); // locator for italy
		
		//action.dragAndDrop(source, target).perform(); // method 1
		
		// method 2 for drag and drop
		action.clickAndHold(source)
		   .moveToElement(target)
		   .release()
		   .perform();


	}

}
