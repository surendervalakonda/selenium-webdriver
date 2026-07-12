package Day11_AlertCmds;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AlertCmdSendKeys {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
WebDriver driver = new ChromeDriver();

WebDriverWait mywait = new WebDriverWait(driver,Duration.ofSeconds(30));
		
		driver.get("https://omayo.blogspot.com/");
		
		// click on button which will invoke popup
		
		driver.findElement(By.id("prompt")).click();
		
		
		
		//wait for the alert to be present using explicit wait
		Alert alert1 =	mywait.until(ExpectedConditions.alertIsPresent());
		
		//switch to the alert popup
		// = driver.switchTo().alert();
		
		// enter values to the text feild present on the alert popup
		
		alert1.sendKeys("webdriver");
		
		
		Thread.sleep(3000);
		
		String text = alert1.getText();
		
		System.out.println(text);
		//alert1.accept();

	}

}
