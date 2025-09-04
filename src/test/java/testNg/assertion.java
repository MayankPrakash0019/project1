package testNg;

import org.testng.Assert;
import org.testng.annotations.Test;

public class assertion {

	@Test
	void hardmeathod() {
		Assert.assertEquals(234,234);//it will pass when condition is  equal 
	}
	@Test
	void hardmeathod2() {
		Assert.assertNotEquals(123, 1234); //it will pass when condition is not equal 
	}
	@Test
	void hardmeathod3() {
		//Assert.assertTrue(10<25);//it will pass when condition will be true
		//Assert.assertTrue(True);
	}
	@Test
	void hardmeathod4() {
		Assert.assertFalse(10>25); //it will pass when condition will be false.
	}
}
