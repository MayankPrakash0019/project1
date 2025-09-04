package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class day3 {

	public static void main(String[] args) {
		// CSS selector 
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize(); //maximize the browser window 
		
		//tag id  tag#id 
		//driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("t-shirts");
		
		//tag class   tag.classname  this is use when we have to locate group of elements 
		//driver.findElement(By.cssSelector(".search-box-text")).sendKeys("Electronics");
		
		//tag attribute tag[attribute='value']
		//driver.findElement(By.cssSelector("[placeholder='Search store']")).sendKeys("t-shirt");
		
		//tag class attribute this use to locate one single or specific element 
		//driver.findElement(By.cssSelector(".search-box-text[name='q']")).sendKeys("iphone");

	}

}
