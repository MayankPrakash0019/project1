package selenium;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class day5 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		//get meathod 
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(3000);
		
		//getTitle()-return tile of the page 
		//System.out.println(driver.getTitle());
		
		//getCurrentURL()-return URL of the page 
		//System.out.println(driver.getCurrentUrl());
		
		//getpageSource()-return  source code of the page 
		//System.out.println(driver.getPageSource());
		
		//getWindowHandle()-return ID of the single Browser Window 
		//String Windowid  = driver.getWindowHandle();
		//System.out.println("window id :"+Windowid);
		
		//getWindowHandles()-return ID's of the multiple browser windows 
		driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		
		Set<String>windowids = driver.getWindowHandles();
		System.out.println(windowids);
        
	}

}
