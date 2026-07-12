package Day7_dropdownelements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DeselectDropDownCmd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
WebDriver driver = new ChromeDriver();
		
		// open the saample application
		driver.get("https://testautomationpractice.blogspot.com/");
		
		WebElement dropdownsingle = driver.findElement(By.id("country"));
		
		
		
		// locate the drop down element 
		WebElement dropdownmultiple = driver.findElement(By.id("colors"));
		
		// Create select object instance and provide dropdown element as argument
		Select sel2 = new Select(dropdownmultiple);
		
		// check if in the dropdown element multiple options can be selected
boolean multiple=	sel2.isMultiple();
		System.out.println("Multiple options can be selected: "+multiple);
		
		// select drop down options
		
		sel2.selectByVisibleText("Red");
		
		sel2.selectByValue("green");
		
		sel2.selectByIndex(6);
		
		sel2.selectByIndex(3);
		
		// Get all selected options from the drop down
		List<WebElement> options= sel2.getAllSelectedOptions();
		
		for(WebElement option:options) {
			
			System.out.println(option.getText());
		}
		
		// Get the first selected option
		
		WebElement firstselected = sel2.getFirstSelectedOption();
		
		System.out.println("First selected option in the drop down is : "+firstselected.getText());
		
		// deselect drop down options
		sel2.deselectByVisibleText("Yellow");
		
		sel2.deselectByValue("red");
		
		sel2.deselectByIndex(6);
		
		
		// get all selected options to verify if the deslected options are not present
		
		List<WebElement> leftoptions = sel2.getAllSelectedOptions();
		
		for(WebElement leftoption:leftoptions ) {
			
			System.out.println(leftoption.getText());
		}
		
		// deselect all selected
		
		sel2.deselectAll();
		
		driver.quit();

	}

}
