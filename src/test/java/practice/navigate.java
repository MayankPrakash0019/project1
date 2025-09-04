package practice;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class navigate {

	public static void main(String[] args) throws MalformedURLException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		//1st meathod 
		//driver.navigate().to("https://uncodemy.com/");
		
		//2nd meathod 
//		URL obj = new URL("https://uncodemy.com/");
//		driver.navigate().to(obj);
		
		
		// how to use URL and navigate .to 		
		//driver.get is only accept string type 
		//navigate .to is accept in string as well as obj formate 
		
		
		//back navigation
		
		driver.navigate().to("https://uncodemy.com/");
		driver.navigate().to("https://uncodemy.com/placement");
		System.out.println(driver.getCurrentUrl());
		Thread.sleep(4000);
		driver.navigate().back();
		System.out.println(driver.getCurrentUrl());
		Thread.sleep(4000);
		driver.navigate().forward();
		System.out.println(driver.getCurrentUrl());
		Thread.sleep(4000);
		driver.navigate().refresh();
		Thread.sleep(4000);
		System.out.println(driver.getCurrentUrl());
		driver.close();
		
	}

}
