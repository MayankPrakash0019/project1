package testNg;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertion {
	 @Test
	void test() {
		//Assert.assertEquals("xyz", "xyt");     //output will false coz it's not equal 
		//Assert.assertNotEquals("123", "may");  // output will true coz it's not equal  
		 
		 boolean bool = 12==12;                 // this both also work same as upper assertion works 
		 //Assert.assertTrue(bool);
		 Assert.assertFalse(bool);
	}
}
