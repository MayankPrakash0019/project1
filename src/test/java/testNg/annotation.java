package testNg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class annotation {
	@BeforeMethod
	void login() {
		System.out.println("system is login ");
	}
	@Test(priority=1)
	void search() {
		System.out.println("in the system ");
	}
	@AfterMethod
	void logout() {
		System.out.println("out of the system");
	}
	@Test(priority=2)
	void addTocart() {
		System.out.println("this is add to cart ");
	}
	@Test(priority=3)
	void payment() {
		System.out.println("this is payment");
	}
}
