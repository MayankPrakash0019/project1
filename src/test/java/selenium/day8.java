package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class day8 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//1) select specific checkbox
		//driver.findElement(By.xpath("//input[@id='sunday']")).click();
		
		//2) select multiple checkbox 
		List<WebElement> check  = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
		
//		for(int i = 0; i<check.size(); i++ )
//		{
//			check.get(i).click();
//		}
//		for(WebElement checkbox:check)
//		{
//			checkbox.click();
//		}
		
		//3) select last 3 checkbox
		
		//total no of checkboxes - how many checkboxes want to select = starting index 
		//7-4 = 3 (starting  index)
//		for(int i=4;i<check.size();i++)
//		{
//			check.get(i).click();
//		}
		
		//4) select first 3 checkbox 
//		for (int i = 0;i<3;i++)
//		{
//			check.get(i).click();
//		}
//		
		//5) un-select the checkbox if they are selected 
		for (int i = 0; i<3;i++)
		{
			check.get(i).click();
		}
		Thread.sleep(5000);
		for (int i = 0;i<check.size();i++)
		{
			if(check.get(i).isSelected())
			{
				check.get(i).click();
			}
		}
		
		
		
	}

}
