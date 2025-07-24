package DependencyMethods;

import org.testng.annotations.Test;

public class PaymentTest {
	
	@Test (priority=1,groups = {"regression","sanity","Unit"})
	void paymentRupees() {
		System.out.println("This is Rupees Payment");
	}
	
	@Test (priority=2,groups = {"regression","sanity"})
	void paymentUSDT() {
		System.out.println("This is USDT payment");
	}
	
	
}
