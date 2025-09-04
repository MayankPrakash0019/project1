package practice;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class window_handle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://www.facebook.com");
		driver.findElement(By.xpath("//a[normalize-space()='Instagram']")).click();
		
		Set<String> window = driver.getWindowHandles();
		//approch
		List<String>windowlist = new ArrayList(window);
		String parent = windowlist.get(0);
		String child = windowlist.get(1);
		System.out.println(driver.getTitle());
		//switch to another tab
		driver.switchTo().window(child);
		System.out.println(driver.getTitle());
	}

}
