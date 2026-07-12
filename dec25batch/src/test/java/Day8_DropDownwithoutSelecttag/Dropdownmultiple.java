package Day8_DropDownwithoutSelecttag;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdownmultiple {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

			WebDriver driver = new ChromeDriver();
			
			// Open the application URL
			
			driver.get("https://testautomationpractice.blogspot.com/");
			driver.manage().window().maximize();
			
			// Locate the drop down webelement 
			
			WebElement muldropdown = driver.findElement(By.id("colors"));
			
			// Create Select instance
			Select sel1 = new Select(muldropdown);
			// isMultiple command can be used to check if multiple options can be selected in drop down
			boolean multiple = sel1.isMultiple();
			System.out.println("Multiple options can be selected :"+multiple);
			
			// select the options in the drop down element
			
			sel1.selectByVisibleText("Blue");
			
			sel1.selectByValue("red");
			
			sel1.selectByIndex(5);
			
			Thread.sleep(4000);
			
			// get the first selected options
		WebElement firstselected =	sel1.getFirstSelectedOption();
		System.out.println("First selected options is : "+firstselected.getText());
		
		
		// to get all selected options
	List<WebElement> selectedoptions=	sel1.getAllSelectedOptions();
	
	for(WebElement selectedoption : selectedoptions) {
		
		System.out.println(selectedoption.getText());
	}
			
			driver.quit();
			
			
			
	}

}
