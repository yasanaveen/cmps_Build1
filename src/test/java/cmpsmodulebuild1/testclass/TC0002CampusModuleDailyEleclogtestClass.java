package cmpsmodulebuild1.testclass;

import java.io.IOException;

import org.testng.annotations.Test;

import cmpsmodulebuild1.pageObjects.CampusModuleDailyElectricityLog;
import cmpsmodulebuild1.pageObjects.LoginPageObjects;

public class TC0002CampusModuleDailyEleclogtestClass extends BaseClass {

	@Test
	public void CampusModuleTest() throws InterruptedException, IOException {

		System.out.println("************ started TC_0002CampusModuleTestclass ***********");
		LoginPageObjects lp = new LoginPageObjects(driver);
		lp.setuserNameAndPassword("mohanr@test.com", "123123");
		log.info("Entered username and password");
		log.info("Clicking on login button");
		// lp.logout();
		log.info("Logged out successfully...");

		CampusModuleDailyElectricityLog cmp = new CampusModuleDailyElectricityLog(driver);
		cmp.clickOnCampusModule();
		log.info("Clicked on Campus module successfully...");
		cmp.clickOnCampusRecordsCard();
		log.info("Clicked on Campus Records card successfully...");
		cmp.clickOnEditBtn();
		log.info("Clicked on Edit button successfully...");
		cmp.enterRemarks("Testing");
		log.info("Entered remarks successfully...");
		cmp.clickOnSaveBtn();
		log.info("Clicked on Save button successfully...");
		cmp.clickOnBackToList();
		log.info("Clicked on Back to List button successfully...");
		
		

		

		//System.out.println("************ completed TC_0002CampusModuleTestclass ***********");

	}

}
