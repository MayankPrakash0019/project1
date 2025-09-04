package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class day4 {

	public static void main(String[] args) {
		// xpath
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		// xpath with single attributes 
		//driver.findElement(By.xpath(" //input[@id='small-searchterms']")).sendKeys("iphone");
		
		//xpath with multiple attributes 
		//driver.findElement(By.xpath("//input[@aria-label='Search store'][@placeholder='Search store']")).sendKeys("t-shirt");
		
		// xpath with 'and' 'or' operator 
//		driver.findElement(By.xpath("//input[@aria-label='Search store' and @placeholder='Search store']")).sendKeys("t-shirt");
//		driver.findElement(By.xpath("//input[@class ='search-box-text' or @placeholder='Search store']")).sendKeys("t-shirt");
		
		//xpath with text() - inner text 
		//driver.findElement(By.xpath("//*[text()=;macbook']")).click();
		
//		boolean status = driver.findElement(By.xpath("//h3[text()='featured']")).isDisplayed();
//		System.out.println(status);
		
		//xpath with contains 
		//driver.findElement(By.xpath("//input[contain(@placeholder,'sea')]")).sendKeys("t-shirt");
		
		//chianed xpath
		
//		boolean status = driver.findElement(By.xpath("//div[@id='logo']/a/img")).isDisplayed();
//		System.out.println(status);
		
		 
		
		
	}
	

}
