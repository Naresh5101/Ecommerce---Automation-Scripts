package DependencyMethods;

import org.testng.annotations.Test;

public class SignUpAllAPP {
	
	
	@Test (priority=1,groups = {"sanity"})
	void SignupByEmail() {
		System.out.println("This is SignupByEmail");
	}
	
	@Test (priority=2,groups = {"sanity"})
	void SignUpByFacebook() {
		System.out.println("This is SignUpByFacebook");
	}
	
	@Test (priority=3,groups = {"sanity"})
	void signupByTwitter() {
		System.out.println("signupByTwitter");
	}

	

}
