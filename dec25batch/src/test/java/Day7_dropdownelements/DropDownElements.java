package Day7_dropdownelements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		// locating the dropdown element
		
		WebElement country_dropdown = driver.findElement(By.id("country"));
		
		Select sel = new Select(country_dropdown);
		
		sel.selectByVisibleText("Canada");
		
		WebElement dropdown_mul = driver.findElement(By.id("colors"));
		
		Select sel2 = new Select(dropdown_mul);
		
		boolean isMultipleSelection = sel2.isMultiple();
		
		System.out.println(isMultipleSelection);
		
		//sel2.selectBy
	}

}
