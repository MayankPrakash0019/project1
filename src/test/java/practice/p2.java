package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class p2 {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://shopnix.io/"); 
	
	driver.manage().window().maximize();
	driver.findElement(By.xpath("//a[normalize-space()='Login']")).click();
	
	driver.findElement(By.xpath("//input[@id='lemail_id']")).sendKeys("smokersmike@gmail.com");
	driver.findElement(By.xpath(" //input[@id='lpassword']")).sendKeys("godamgaram");
	Thread.sleep(3000);
	driver.findElement(By.xpath(" //button[normalize-space()='Login']")).click();

	}

}
