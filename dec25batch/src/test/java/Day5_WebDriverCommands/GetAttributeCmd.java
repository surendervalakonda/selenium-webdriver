package Day5_WebDriverCommands;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAttributeCmd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://omayo.blogspot.com/");
		
		// get Attribute of search 
		
		String attb= driver.findElement(By.xpath("//input[@title='search' and @type='submit']")).getAttribute("value");
		System.out.println("Value attribute value is : "+attb);
		driver.close();
	}

}
