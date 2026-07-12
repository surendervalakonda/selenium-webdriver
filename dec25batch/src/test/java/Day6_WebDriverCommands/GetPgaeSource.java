package Day6_WebDriverCommands;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetPgaeSource {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.amazon.in/");
		// getPageSource command is used to get the page source of the webpage
		String pagesource = driver.getPageSource();
		System.out.println(pagesource);
		
		driver.quit();
		
		

	}

}
