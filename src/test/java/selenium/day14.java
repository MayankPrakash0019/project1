package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class day14 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.get("https://firstcry.com/");
		driver.manage().window().maximize();

		WebElement access = driver.findElement(By.xpath(" (//a[contains(text(),'BOY FASHION')])[1]"));
		WebElement toys = driver.findElement(By.xpath("//li[@class='M14_42 categry']//a[contains(text(),'Toys')]"));
		WebElement jacket=	driver.findElement(By.xpath("//a[normalize-space()='Gear']"));
		Thread.sleep(7000);
		Actions acts= new Actions(driver); 
		
		//mouse hover
		acts.moveToElement(toys).moveToElement(access).moveToElement(jacket).build().perform();
	}

}
