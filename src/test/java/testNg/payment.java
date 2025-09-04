package testNg;

import org.testng.annotations.Test;

public class payment {

	@Test(priority=1,groups={"sanity","regression","funcational"})
	void paymentInRupees()
	{
		System.out.println("payment in Rupees");
	}
	
	@Test(priority=2,groups={"sanity","regression"})
	void paymentInDollar() {
		System.out.println("payment in dollar ");
	}
	
	
}
