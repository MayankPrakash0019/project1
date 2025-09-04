package testNg;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class test1 {
	@Test
	void abc() {
		System.out.println("this is abc from test1");
	}
	@BeforeTest
	void bf() {
		System.out.println("this is Before Test ");
	}
	
}
