package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class keyboard_action {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		 //driver.manage().window().maximize();
		 driver.get("https://ctxt.io/");
		 Thread.sleep(5000);
		 
		 driver.findElement(By.xpath("//div[@id='editable']")).sendKeys("my name is mayank ");
		 //control A 
		 Actions at = new Actions(driver);
		 at.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();
		 Thread.sleep(1000);
		 //control C 
		 at.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();
		 
		 // press TAB 
		 at.keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
		 
		 //control V 
		 at.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).perform();
		 at.keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
	}

}
