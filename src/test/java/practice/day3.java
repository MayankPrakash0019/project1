package practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class day3 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		 driver.get("https://www.facebook.com/");
		 driver.manage().window().maximize();
		 
		 List<WebElement> tagLink =  driver.findElements(By.tagName("input"));
		 System.out.println(tagLink.size());
		 
		
	}

}
