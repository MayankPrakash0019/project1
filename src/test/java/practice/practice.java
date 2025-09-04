package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class practice {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		//driver.get("https://medimention.com/");
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		

//		driver.findElement(By.cssSelector("input[id='contact-name']")).sendKeys("Mayank Prakash");
//		driver.findElement(By.cssSelector("input[id='contact-email']")).sendKeys("mayank@123gmail.com");
//		driver.findElement(By.cssSelector("input[id='contact-phone']")).sendKeys("74982734123");
//		driver.findElement(By.cssSelector("textarea[id='contact-message']")).sendKeys("hi mayank this side . Hope you are  good ");
//		Thread.sleep(4000);
//		driver.findElement(By.cssSelector("button[class='btn btn-inverse btn-submit']")).click();
//		Thread.sleep(4000);
//		driver.quit();
		
		driver.findElement(By.xpath(" //input[@placeholder='Username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		driver.findElement(By.xpath(" //button[normalize-space()='Login']")).click();
		
		
		
		
		
		
	}

}
