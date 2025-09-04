package testNg;

import org.testng.annotations.Test;

public class signupTest {

	@Test(priority=1,groups={"regression"})
	void signupByEmail()
	{
		System.out.println("this is signup Email ....");
	}
	
	@Test(priority=2,groups={"regression"})
	void signupByFacebook() {
		System.out.println("this is signup Facebook ....");
	}
	
	@Test(priority=3,groups={"regression"})
	void signupByTwitter() {
		System.out.println("this is signup Twitter....");
	}
}
