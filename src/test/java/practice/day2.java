package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class day2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		driver.findElement(By.name("field-keywords")).sendKeys("t-shirt");
		Thread.sleep(2000);
		driver.findElement(By.id("nav-search-submit-button")).click();
		
	}

}
