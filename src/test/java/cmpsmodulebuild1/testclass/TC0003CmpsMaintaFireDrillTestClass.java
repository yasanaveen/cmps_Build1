package cmpsmodulebuild1.testclass;

import org.testng.annotations.Test;

import cmpsmodulebuild1.pageObjects.CampusMainFireDrillPageOjects;
import cmpsmodulebuild1.pageObjects.CampusModuleDailyElectricityLog;
import cmpsmodulebuild1.pageObjects.LoginPageObjects;

public class TC0003CmpsMaintaFireDrillTestClass extends BaseClass {

	@Test
	public void CampusMaintananceFireDrillTest() throws InterruptedException {
		System.out.println("************ started TC_0003CmpsMaintaFireDrillTestClass ***********");
		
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
		
		CampusMainFireDrillPageOjects cmpfire = new CampusMainFireDrillPageOjects(driver);
		cmpfire.clickOnCampusMaintanance();
		log.info("Clicked on Campus Maintanance successfully...");
		cmpfire.clickOnFilterBtn();
		log.info("Clicked on Filter button successfully...");
		cmpfire.clickOnSearchBtn();
		log.info("Clicked on Search button successfully...");
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
