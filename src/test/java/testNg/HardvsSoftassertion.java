package testNg;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardvsSoftassertion {
	
	//@Test
	void hard_assertion() {
		System.out.println("test start...");
		
		Assert.assertTrue( 123==121 );
		
		System.out.println("test finish....");
	}
	@Test
	void soft_assertion()
	{
		System.out.println("test start.....");
		
		SoftAssert sa = new SoftAssert();
		
		sa.assertTrue(123==124);
		
		System.out.println("test finish...");
		
		sa.assertAll();
	}
}
