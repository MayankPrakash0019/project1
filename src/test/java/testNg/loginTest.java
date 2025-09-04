package testNg;

import org.testng.annotations.Test;

public class loginTest {

	@Test(priority=1,groups={"sanity"})
	void loginByEmail()
	{
		System.out.println("this is login Email ....");
	}
	
	@Test(priority=2,groups={"sanity"})
	void loginByFacebook() {
		System.out.println("this is login Facebook ....");
	}
	
	@Test(priority=3,groups={"sanity"})
	void loginByTwitter() {
		System.out.println("this is login Twitter....");
	}
}
