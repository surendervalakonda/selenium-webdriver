package Day4_FEByXpathCSS;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementCommands {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://omayo.blogspot.com/");
		
		boolean chkbutton2 = driver.findElement(By.id("but2")).isDisplayed();
		
		System.out.println("Button2 is displayed: "+chkbutton2);
		
		boolean bt2isEnabled = driver.findElement(By.id("but2")).isEnabled();
		
		System.out.println("Button2 is enabled :"+bt2isEnabled);
		
		boolean bt1isEnabled = driver.findElement(By.id("but1")).isEnabled();
		
		System.out.println("Button1 is enabled :"+bt1isEnabled);
		
		
		boolean chk1selected = driver.findElement(By.id("checkbox1")).isSelected();
		
		System.out.println("Checkbox1 is selected : "+chk1selected);
		
		boolean chk2selected = driver.findElement(By.id("checkbox2")).isSelected();
		
		System.out.println("Checkbox2 is selected : "+chk2selected);
		
		driver.close();

	}

}
