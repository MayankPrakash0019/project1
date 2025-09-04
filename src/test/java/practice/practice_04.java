package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class practice_04 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Mayank Prakash");
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("mayank1245@gmail.com");
		driver.findElement(By.xpath("//input[@id='phone']")).sendKeys("1234567890");
		driver.findElement(By.xpath("//textarea[@class='form-control']")).sendKeys("jaitpur enxt ");
		driver.findElement(By.xpath(" //input[@id='male']")).click();
		driver.findElement(By.xpath("//input[@id='monday']")).click();
		driver.findElement(By.xpath("//select[@id='colors']//option[3]")).click();
		driver.findElement(By.xpath("//option[@value='lion']")).click();
		
		
		

	}

}
