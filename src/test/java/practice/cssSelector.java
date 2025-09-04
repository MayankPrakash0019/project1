package practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class cssSelector {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://medimention.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		//css selector 
		/* Type of CSS 
		 * Tag ID 
		 * Tag Class 
		 * Tag Attribute 
		 * Tag Class Attribute
		 */
		
		//tag id 
		//driver.findElement(By.cssSelector("input#email")).sendKeys("Mayank@gmail.com");
		
		//tag class  
		//List<WebElement>className = driver.findElements(By.cssSelector("input.form-control"));
		//System.out.println(className.size());
		//className.get(0).sendKeys("mayank");
		
		// tag Attribute 
		driver.findElement(By.cssSelector("input[id='banner-email']")).sendKeys("mayank@123gmail.com");
		
		//tag class attribute 
		//driver.findElement(By.cssSelector("input.form-control[id='banner-phone']")).sendKeys("1234567890");
		
	}

}
