package testNg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataprovider {
    WebDriver driver;
	@BeforeClass
	void set() {
		driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
	}
	@Test(dataProvider="logindt")
	void testlogin(String username, String password ) throws InterruptedException {
		driver.findElement(By.xpath(" //input[@placeholder='Username']")).sendKeys(username);
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(password);
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		Thread.sleep(3000);
		
		boolean dashboard = driver.findElement(By.xpath(" //h6[normalize-space()='Dashboard']")).isDisplayed();
		 if(dashboard)
		 {
			 driver.findElement(By.xpath("//i[contains(@class,'oxd-icon bi-caret')]")).click();
			 driver.findElement(By.xpath("//a[normalize-space()='Logout']")).click();
			 Assert.assertTrue(true);
		 }
		 else {
			 Assert.fail();
		 }
		 
	}
	@AfterClass
	void tearDown()
	{
		driver.quit();
	}
	
	
	@DataProvider(name="logindt")
	String [][] loginData(){
		 String data[][]={{"amdin","amidn123"},
				          {"admin","admin123"},
				          {"amidn","adidn123"},
				          {"admin","amdn123"}};
		 return data;
	}
}
