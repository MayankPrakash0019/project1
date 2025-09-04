package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class day12 {

	public static void main(String[] args) {
		// 
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//1 find total number of rows in a table 
		int rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size(); //multiple table 
		//int rows=driver.findElements(By.tagName("tr")).size();
		System.out.println("number of table :"+rows);
		
		//2 find the total number of columns in a table 
		
		int col = driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
		//int col = driver.findElements(By.tagName("th")).size();
		
		System.out.println("number of colmun : "+ col);
		
		//3 Read data from specific row and column (ex: 5th row and column)
		
		String str=driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[1]")).getText();
		//System.out.println(str); //Master In Selenium

		//4) Read data from all the rows and column 
		
		for(int r=2;r<=rows;r++)
		{
			for(int c=1;c<col;c++)
			{
				String value= driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
				System.out.println(value+"\t");
			}
			System.out.println();
		}
		
	}

}
