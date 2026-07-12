package Day9_HandlingFrames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFramesCmd {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		WebDriver driver = new ChromeDriver();
		
		
		// open the sample application which as frames in it
		
		driver.get("https://ui.vision/demo/webtest/frames/");
		
		WebElement frame = driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
		//switch to frame1
		
		driver.switchTo().frame(frame);
		
		driver.findElement(By.name("mytext1")).sendKeys("testing ..");
		
		//switch the control to main page
		driver.switchTo().defaultContent();
		
		// Declare the frame webelement
		WebElement text2_frame = driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
		
		
		
		// switch to frame with text2 text feild
		driver.switchTo().frame(text2_frame);
		
		driver.findElement(By.name("mytext2")).sendKeys("Entering Values for text2 ..");
		
		// switch to main page
		
		driver.switchTo().defaultContent();
		
		// declare the frame3 
		
		WebElement text3_frame = driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
		
		
		// switch to frame with text3 feild
		driver.switchTo().frame(text3_frame);
		
		// enter values in the text3 feild
		driver.findElement(By.name("mytext3")).sendKeys("Entering values in mytext3 feild..");
		
		// declare the inner frame part of frame 3
		
		WebElement innerframe = driver.findElement(By.xpath("//iframe[@src='https://docs.google.com/forms/d/1yfUq-GO9BEssafd6TvHhf0D6QLDVG3q5InwNE2FFFFQ/viewform?embedded=true']"));
		
		// switch to inner frame part of frame3
		
		driver.switchTo().frame(innerframe);
		
		driver.findElement(By.id("i21")).click();
		
		Thread.sleep(3000);
		
		//switch to Parent Frame
		driver.switchTo().parentFrame();
		
		driver.findElement(By.name("mytext3")).sendKeys("Reentering values in mytext3 feild..");
		driver.close();
	}

}
