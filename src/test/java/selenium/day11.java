package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class day11 {

	public static void main(String[] args) {
		// dropDown
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		
		WebElement dropdown = driver.findElement(By.xpath(" //select[@id='country']"));
		Select country = new Select(dropdown);
		country.selectByValue("india");
		//country.selectByVisibleText("france"); //this is also work same 
		//country.selectByIndex(2); // this is also work the same
		
		List<WebElement> count = country.getOptions();
		System.out.println(count.size());
//		for(int i =0;i<count.size();i++)
//		{
//			System.out.println(count.get(i).getText());
//		}
		for(WebElement op:count)
		{
			System.out.println(op.getText());
		}

	}

}
