package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import com.sun.tools.javac.util.List;

public class day2 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.opencart.com/");
		driver.manage().window().maximize();
		
		//locator
		//name 
		//drive.findElement(By.name("q")).sendKeys("mac");
		
		//id
//		boolean id_loc = drive.findElement(By.id("container")).isDisplayed();
//		System.out.println(id_loc);
		
		//linkText and PartialLinkText
		//drive.findElement(By.linkText("Mobiles")).click();
		//drive.findElement(By.partialLinkTexList<A>oy")).click(); //not prefer 
		
		//className
//		List<WebElement>headerLinks =  drive.findElement(By.className("list-inline-item"));
//		System.out.println("total number of header links : "+headerLinks.size());
		
		//tagName
//		List<WebElement> links = driver.findElements(By.tagName("a"));
//		System.out.println("total number of links : "+links.size());
		
		// to find total number of images 
//		List<WebElement> images = driver.findElements(By.tagName("img"));
//		System.out.println("total number of images : "+images.size());
		
	}

}
