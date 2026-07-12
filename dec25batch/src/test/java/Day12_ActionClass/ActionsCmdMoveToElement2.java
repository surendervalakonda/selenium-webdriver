package Day12_ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsCmdMoveToElement2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		Actions action = new Actions(driver);
		
		// open the application
		driver.get("https://www.myntra.com/");
		
		
		WebElement menuMenu = driver.findElement(By.linkText("Men"));
		WebElement tshirts = driver.findElement(By.linkText("T-Shirts"));
		
		// moveToElement Men and then moveToElement T-shirts and then click on T-Shirts
		action.moveToElement(menuMenu).moveToElement(tshirts).click().perform();

	}

}
