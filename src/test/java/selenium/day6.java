package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class day6 {

	public static void main(String[] args) {
		//Conditional meathods 
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/register");
		driver.manage().window().maximize();
		
		//isDisplayed()
		 //WebElement logo = driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
		 //System.out.println("logo is present: "+logo.isDisplayed()); //true
		
		//isEnabled()
		//boolean status = driver.findElement(By.xpath("//input[@id='FirstName']")).isEnabled();
		//System.out.println("Enable status : "+status);
		
		//isSeslected()
//		WebElement male_rd = driver.findElement(By.xpath("//input[@id='gender-male']"));
//		WebElement female_rd = driver.findElement(By.xpath("//input[@id='gender-female']"));
//		
//		System.out.println("Before Selection...");
//		System.out.println(male_rd.isSelected());
//		System.out.println(female_rd.isSelected());
//		
//		System.out.println("after Selection... ");
//		male_rd.click();
//		
//		System.out.println(male_rd.isSelected());
//		System.out.println(female_rd.isSelected());
		
		
		//close() - is close only single window 
		//quit() - is close multiple windows 
		
		
		
		
		 
		 

	}

}
