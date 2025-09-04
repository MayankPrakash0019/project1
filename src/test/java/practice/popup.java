package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class popup {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stubW
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://uncodemy.com");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.findElement(By.xpath(" //div[@id='chat-container']"));
		Thread.sleep(9000);
		driver.findElement(By.xpath("//i[@class='xmark chatb']")).click();
		driver.quit();
		
		
	}

}
