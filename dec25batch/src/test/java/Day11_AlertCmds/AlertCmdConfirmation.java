package Day11_AlertCmds;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertCmdConfirmation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://omayo.blogspot.com/");
		
		// click on button which will invoke popup
		
		driver.findElement(By.id("confirm")).click();
		
		Alert alert1 = driver.switchTo().alert();
		
		String confirmationMsg = alert1.getText();
		
		System.out.println("Text present on the confirmation alert popup is :"+confirmationMsg);
		alert1.accept();
		
driver.findElement(By.id("confirm")).click();
		
		Alert alert2 = driver.switchTo().alert();
		
		alert2.dismiss();
		

	}

}
