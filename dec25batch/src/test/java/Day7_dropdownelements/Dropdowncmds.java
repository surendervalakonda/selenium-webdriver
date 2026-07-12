package Day7_dropdownelements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdowncmds {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		WebDriver driver = new ChromeDriver();
		
		// open the application url
		driver.get("https://testautomationpractice.blogspot.com/");
		
		driver.manage().window().maximize();
		
		
		// locate the dropdown element
		WebElement dropdownelement = driver.findElement(By.id("country"));
	
		
		// initialize the select class
		Select sel = new Select(dropdownelement);
		
		// Select the dropdown items by VisibleText
		sel.selectByVisibleText("India");
		Thread.sleep(3000);
		// Select by Value
		sel.selectByValue("uk");
		Thread.sleep(3000);
		// select by index
		sel.selectByIndex(3);
		
		// get the count of all the items listed in drop down
	List<WebElement> options = sel.getOptions();
	// get the count of the items use options.size
	int count = options.size();
	
	System.out.println("Number of items present in the drop down are :"+count);
		
		for(WebElement option:options) {
			if(option.getText().equals("Japan")) {
			//if((option.getText())equals("Japan")) {
				System.out.println("Test Case Passed, Japan is listed");
				break;
			}
			
		}

	}

}
