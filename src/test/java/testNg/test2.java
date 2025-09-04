package testNg;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class test2 {
	@Test
	void xyz() {
		System.out.println("this is xyz from test2");
	}
	@AfterTest
	void at() {
		System.out.println("this is after Test");
	}
}
