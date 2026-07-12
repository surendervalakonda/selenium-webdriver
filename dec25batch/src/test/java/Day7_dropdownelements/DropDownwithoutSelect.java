package Day7_dropdownelements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropDownwithoutSelect {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.jqueryscript.net/demo/Drop-Down-Combo-Tree/");
		
		// locate the dropdown element
		
		WebElement dropdown1 = driver.findElement(By.id("justAnInputBox"));
		//click on the drop down to get all the options 
		
		dropdown1.click();
		
		driver.findElement(By.xpath("//span[@data-id='0' and @class='comboTreeItemTitle']/input[@type='checkbox']")).click();
		
		
		List<WebElement> elements = driver.findElements(By.xpath("//div[@class='comboTreeDropDownContainer' and @style='display: block;']//span[@class='comboTreeItemTitle']"));
		
		for(WebElement option:elements) {
			
			System.out.println(option.getText());
		}
	}

}
