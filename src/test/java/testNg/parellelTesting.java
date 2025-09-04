package testNg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;

public class parellelTesting {
	
	WebDriver driver;
	@BeforeClass
	@Parameters({"browser"})
	void start(String bro) throws InterruptedException {
		
		//driver = new ChromeDriver();
		switch(bro){
		case "Chrome": driver = new ChromeDriver();
		break;
		case "Edge" : driver = new EdgeDriver();
		break;
		case "Firefox": driver = new FirefoxDriver();
		break;
		default : System.out.println("invalid browser ");
		}
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
	}
	@Test
	void login() throws InterruptedException
	{
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']")).click();
		Thread.sleep(2000);
	}
	@AfterClass
	void close() {
		driver.quit();
	}
}
