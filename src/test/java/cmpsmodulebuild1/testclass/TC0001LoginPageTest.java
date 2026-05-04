package cmpsmodulebuild1.testclass;

import java.io.IOException;
import org.testng.annotations.Test;
import cmpsmodulebuild1.pageObjects.LoginPageObjects;

public class TC0001LoginPageTest extends BaseClass {

	@Test
	public void LoginPageTest() throws IOException, InterruptedException {

		System.out.println("************ started TC_0001LoginPageTestClass ***********");
		LoginPageObjects lp = new LoginPageObjects(driver);
		lp.setuserNameAndPassword("mohanr@test.com", "123123");
		log.info("Entered username and password");
		log.info("Clicking on login button");
		// lp.logout();
		log.info("Logged out successfully...");
		System.out.println("************ completed TC_0001LoginPageTestClass***********");
	}

}
