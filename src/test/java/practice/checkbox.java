package practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class checkbox {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='monday']")).click();
		List<WebElement>check = driver.findElements(By.xpath("//input[@class='form-check-input'and @type='checkbox'] "));
		
		for(int i = 0;i< check.size();i++)
		{
			check.get(i).click();
		}
		
//		for(WebElement i : check)
//		{
//			if(i.isSelected()==true)
//			{
//				continue;
//			}
//			else {
//				i.click();
//			}
//		}
	}

}
