package Day5_WebDriverCommands;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class GetScreenshotAS {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		Thread.sleep(5000);
		
		driver.get("https://www.amazon.in/");
		driver.findElement(By.id("nav-search-bar-form")).isDisplayed();
		// Typecast using TakesScreenshot
		File pagescreenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		
		FileHandler.copy(pagescreenshot, new File(System.getProperty("user.dir")+"\\fullpage.png"));
		
		File logo = driver.findElement(By.id("nav-search-bar-form")).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(logo, new File(System.getProperty("user.dir")+"\\logoscreenshot.png"));
		
		
		driver.quit();
	}

}
