package Day12_ActionClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ActionsCmdDoubleClick {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		WebDriverWait mywait = new WebDriverWait(driver,Duration.ofSeconds(30));
		Actions action = new Actions(driver);
		
		// maximize the browser window
		driver.manage().window().maximize();
		
		// open the application
		driver.get("https://demoqa.com/buttons");
		
		
		// Locate the webelement on which you want to perform double click
		WebElement btnDouble = mywait.until(ExpectedConditions.visibilityOfElementLocated(By.id("doubleClickBtn")));
		//WebElement btnDoubleClick = driver.findElement(By.id("doubleClickBtn"));
		
		action.doubleClick(btnDouble).perform();
		//Check whether double click is successful
		String msg = driver.findElement(By.id("doubleClickMessage")).getText();
		
		System.out.println(msg);

	}

}
