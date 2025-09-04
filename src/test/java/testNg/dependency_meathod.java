package testNg;

import org.testng.Assert;
import org.testng.annotations.Test;

public class dependency_meathod {
	@Test
	void login() {
		Assert.assertTrue(true);
	}
	@Test(priority=2,dependsOnMethods= {"login"})
	void search()
	{
		Assert.assertTrue(true);
	}
	@Test(priority=3,dependsOnMethods= {"login"})
	void addToCart() {
		Assert.assertTrue(false);
	}
	
	@Test(priority=4,dependsOnMethods= {"addToCart"})
	void payment() {
		Assert.assertTrue(true);
	}
    @Test(priority=5,dependsOnMethods= {"login"})
    void logout() {
    	Assert.assertTrue(true);
    }
}
