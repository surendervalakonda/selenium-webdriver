package Day5_WebDriverCommands;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FESByTagName {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		Thread.sleep(3000);
		//driver.get("https://www.amazon.in/");
		driver.get("https://omayo.blogspot.com/");
		List<WebElement> links = driver.findElements(By.tagName("a"));
		
		for(WebElement link:links) {
			
			String url = link.getAttribute("href");
			System.out.println("url of the link is : "+url);
		}
		
		//driver.close();
	}
	
	

}
