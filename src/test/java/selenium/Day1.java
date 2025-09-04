package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day1 {

	public static void main(String[] args) {
		//ChromeDriver driver = new ChromeDriver();
		WebDriver d = new ChromeDriver();
		
		// open URL 
		d.get("https://pdfroom.com/");
		
		//validate title should be "Your Store"
		
		String act_title = d.getTitle();
		if(act_title.equals("PDF Room - Your Search Engine For Free PDFs"))
		{
			System.out.println("Test Passed");
		}
		else
		{
			System.out.println("Test Failed");
		}
		// browser close 
		d.close();
	}

}
