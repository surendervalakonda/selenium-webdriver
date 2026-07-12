package Day12_ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionCmdRightClick {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
				// TODO Auto-generated method stub
				
				// initialize the driver instance
				WebDriver driver = new ChromeDriver();
				
				// Create Object instance for the Action class
				Actions action1 = new Actions(driver);
				
				// maximize the browser
				driver.manage().window().maximize();
				
				// open the application
				driver.get("https://demoqa.com/buttons");
				
				// Initialize the webelement on which right click need to be performed
				WebElement rightclickbtn = driver.findElement(By.id("rightClickBtn"));
				
				// Use contextClick to perform the right click operation on the webelement
				action1.contextClick(rightclickbtn).perform();
				
				// Check whether right click is performed or not by verifying the text present after clicking
				String rightclicktext = driver.findElement(By.id("rightClickMessage")).getText();
				
				System.out.println(rightclicktext);
				
				driver.quit();
				

			}

		


	}


