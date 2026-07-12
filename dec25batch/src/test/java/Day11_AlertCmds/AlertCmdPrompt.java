package Day11_AlertCmds;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertCmdPrompt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://omayo.blogspot.com/");
		
		// click on button which will invoke popup
		
		driver.findElement(By.id("alert1")).click();
		
		// switch to alert
		
		Alert alert1 = driver.switchTo().alert();
		
		// click on ok on alert popup
		
		String alertMsg = alert1.getText();
		
		System.out.println("Text present on the popup is :"+alertMsg);
		
		alert1.accept();
		
		driver.quit();

	}

}
