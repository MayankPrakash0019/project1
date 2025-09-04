package testNg;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

public class annotation2 {
	@BeforeClass
	void login() {
		System.out.println("this is login ");
	}
	@Test(priority=1)
	void search() {
		System.out.println("this is search ");
	}
	@AfterClass
	void logout() {
		System.out.println("this is logout");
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
