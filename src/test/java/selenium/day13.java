package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class day13 {

	public static void main(String[] args) {
		// dynamic pagination 
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.ecomdeveloper.com/demo/admin/index.php");
		driver.manage().window().maximize();
		
		WebElement username=driver.findElement(By.xpath("//input[@id='input-username']"));
		username.clear();
		username.sendKeys("demoadmin");
		
		WebElement password = driver.findElement(By.xpath("//input[@id='input-password']"));
		password.clear();
		password.sendKeys("demopass");
		
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		
		driver.findElement(By.xpath("//a[normalize-space()='Catalog']")).click();
		driver.findElement(By.xpath("//li[@class='active']//a[contains(text(),'Categories')]")).click();
		
		//showing 1 -10 of 1909 (1909 pages)
		String text=driver.findElement(By.xpath("//div[contains(text(),'pages')]")).getText();
		int total_pages =Integer.parseInt(text.substring(text.indexOf("(")+1,text.indexOf("pages")-1));
		
		//repeating pages 
		for(int p=1;p<=5;p++)
		{
			if(p>1)
			{
				WebElement active_page = driver.findElement(By.xpath("ul[@class='pagination']//*[text()="+p+"]"));
				active_page.click();
				
			}
		}
		
		
		
	}

}
