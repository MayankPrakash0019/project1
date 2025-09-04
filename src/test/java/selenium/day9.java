package selenium;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class day9 {

	public static void main(String[] args) throws InterruptedException {
		//handle Alerts
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
		
		//1)normal alert with OK button 
		
//		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();
//		Thread.sleep(5000);
		//driver.switchTo().alert().accept();
//		Alert myalert=driver.switchTo().alert();
//		System.out.println(myalert.getText());
//		myalert.accept();
		
		//2)confirmation Alert - OK & Cancel 
		
//		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();
//		Thread.sleep(5000);
		
		//driver.switchTo().alert().accept(); //close alert using OK button 
		//driver.switchTo().alert().dismiss(); // close alert using cancle button 
		
		//3)prompt alert sendkey - ok and cancle 
		
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
		
		driver.switchTo().alert().sendKeys("Hi this is mayank hope you are doing good.");
		Thread.sleep(5000);
		//driver.switchTo().alert().accept();
		driver.switchTo().alert().dismiss();
		
		
		
		
		
		
		
		
		
		 
		
		
		
		
		
	}

}
