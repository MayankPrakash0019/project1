package practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class p6 {

	public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[text()='Admin']")).click();
		Thread.sleep(2000);
		List <WebElement> li = driver.findElements(By.xpath("//input[@class='oxd-input oxd-input--active' ]"));
		li.get(1).sendKeys("Viki");
		List <WebElement> ess = driver.findElements(By.xpath("//div[@tabindex='0']"));
		ess.get(0).click();
		
		Actions act = new Actions(driver);
		Thread.sleep(1000);
		act.keyDown(Keys.ARROW_DOWN).keyUp(Keys.ARROW_DOWN).perform();
		//act.keyDown(Keys.DOWN).keyUp(Keys.DOWN);
		act.keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
		driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("vikash");
		List <WebElement> status = driver.findElements(By.xpath("//div[@tabindex='0']"));
		status.get(1).click();
		Actions act1 = new Actions(driver);
		
		act.keyDown(Keys.ARROW_DOWN).keyUp(Keys.ARROW_DOWN).perform();
		//act.keyDown(Keys.DOWN).keyUp(Keys.DOWN);
		act.keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
		
	}


	}


