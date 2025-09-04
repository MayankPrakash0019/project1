package practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class webelement {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://medimention.com/");
		driver.manage().window().maximize();
		
		List<WebElement> name = driver.findElements(By.xpath("//input[@name=\"name\"]"));
//		name.get(0).sendKeys("mayank");
//		Thread.sleep(5000);
//		name.get(1).sendKeys("depanshu");
		
	}

}
