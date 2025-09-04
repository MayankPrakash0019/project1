package testNg;

import org.testng.Assert;
import org.testng.annotations.Test;

public class assertion1 {
	@Test
	void ast() {
		String exp_title = "my title";
		String act_title = "my ttle";
		
		if(exp_title.equals(act_title)) {
			 System.out.println("test passed");
			 Assert.assertTrue(true);
		}
		else {
			System.out.println("test failed");
			Assert.assertTrue(false);
		}
		//Assert.assertEquals(exp_title, act_title);
	}

}
