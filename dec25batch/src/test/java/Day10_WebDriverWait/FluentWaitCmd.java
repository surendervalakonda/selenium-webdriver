package Day10_WebDriverWait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FluentWaitCmd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		//using fluent wait user can specify the custom polling time and can mention to ignore exception
		Wait<WebDriver> mywait = new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(30))
				.pollingEvery(Duration.ofSeconds(5))
				.ignoring(NoSuchElementException.class);
		
		// open the application
				driver.get("https://the-internet.herokuapp.com/dynamic_loading");
				
				driver.findElement(By.linkText("Example 1: Element on page that is hidden")).click();
				//This is for visibility of element 
				//WebElement btnstart= mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@xpath='1']")));
				//This is for element to be clickable
				WebElement btnstart = mywait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Start']")));
				btnstart.click();
				
				mywait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[@id='loading']")));
				
				WebElement txthello = mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h4[normalize-space()='Hello World!']")));
				
				String text = txthello.getText();
				System.out.println("Text present is :"+text);
				
				driver.quit();
		
		
								
				

	}

}
