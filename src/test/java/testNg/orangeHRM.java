package testNg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class orangeHRM {
   WebDriver driver;
   
  @Test(priority=1)
	void openapp() 
    {
	    driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");	
	}
     @Test(priority=2)
    void login() {
    	 driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
 		driver.findElement(By.xpath(" //input[@placeholder='Password']")).sendKeys("admin123");
 		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
    }
     @Test(priority=3)
     void admin() {
    	 driver.findElement(By.xpath("//span[normalize-space()='Admin']")).click();
     }
     @Test(priority=4)
     void action() {
    	 driver.findElement(By.xpath("//div[@class='oxd-input-group oxd-input-field-bottom-space']//div//input[@class='oxd-input oxd-input--active']")).sendKeys("Mayank Prakash");
 		driver.findElement(By.xpath("//i[@class='oxd-icon bi-caret-down-fill oxd-select-text--arrow']")).click();
 		driver.findElement(By.xpath("//div[normalize-space()='ESS']")).click();
 		
 		driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("mayank@019");
 		driver.findElement(By.xpath("(//i[@class='oxd-icon bi-caret-down-fill oxd-select-text--arrow'])[2]")).click();
     }
     @Test(priority=5)
     void logout() {
    	 driver.findElement(By.xpath("//a[normalize-space()='Logout']")).click();
     }
     @Test(priority=6)
     void close() {
    	 driver.close();
     }
     
     
     
     
     
   }

