package practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class dropdown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		
		WebElement dropdown = driver.findElement(By.xpath(" //select[@id='country']"));
		Select country = new Select(dropdown);
		//Thread.sleep(5000);
		//country.selectByValue("japan");
		//Thread.sleep(5000);
		
		
		List<WebElement> count = country.getOptions();
		System.out.println(count.size());
		for(int i =0;i<count.size();i++)
		{
			System.out.println(count.get(i).getText());
		}
		driver.quit();

	}

}
