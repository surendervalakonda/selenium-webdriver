package Day1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserCommands {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		//WebDriver driver = new FirefoxDriver();
		//WebDriver driver = new EdgeDriver();
		
		//WebDriver driver1 = new FirefoxDriver();
		/*
		Multi line comments
		
		
		*/
		// open the application url
		//driver.get("");
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		
		// Get the title of the page
		String title = driver.getTitle();
		System.out.println("Title of the page is : "+title);
		
		
		// Get the current page url 
		String current_url = driver.getCurrentUrl();
		System.out.println("URL of the page is : "+current_url);
		
		
		// close the current browser window
		driver.close();

	}

}
