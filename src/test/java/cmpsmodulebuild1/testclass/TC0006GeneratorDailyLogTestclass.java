package cmpsmodulebuild1.testclass;

import org.testng.annotations.Test;

import cmpsmodulebuild1.pageObjects.CampusMainFireDrillPageOjects;
import cmpsmodulebuild1.pageObjects.CampusModuleDailyElectricityLog;
import cmpsmodulebuild1.pageObjects.CleaningObjects;
import cmpsmodulebuild1.pageObjects.GeneratorDailyLogObjects;
import cmpsmodulebuild1.pageObjects.LoginPageObjects;

public class TC0006GeneratorDailyLogTestclass extends BaseClass {

	public CampusModuleDailyElectricityLog cmp;

	@Test
	public void GeneratorLogTest() throws InterruptedException {

		System.out.println("************ started GeneratorLogTestclass ***********");

		LoginPageObjects lp = new LoginPageObjects(driver);
		lp.setuserNameAndPassword("mohanr@test.com", "123123");
		log.info("Entered username and password");
		log.info("Clicking on login button");
		// lp.logout();
		log.info("Logged out successfully...");

		cmp = new CampusModuleDailyElectricityLog(driver); // campus module daily electricity log page object
		cmp.clickOnCampusModule();
		log.info("Clicked on Campus module successfully...");
		cmp.clickOnCampusRecordsCard();
		log.info("Clicked on Campus Records card successfully...");

		CampusMainFireDrillPageOjects cmpfire = new CampusMainFireDrillPageOjects(driver);
//		cmpfire.clickOnCampusMaintanance();
//		log.info("Clicked on Campus Maintanance successfully...");
//		Thread.sleep(2000);

//		CleaningObjects cln = new CleaningObjects(driver);
//		cln.clickOnMaintenanceTypeDropdown();
//		log.info("click on maintanance dpdown...");

		GeneratorDailyLogObjects genlog = new GeneratorDailyLogObjects(driver);
		genlog.clickOnGeneratorLogTab();
		log.info("Clicked on Generator Log tab successfully...");

		cmpfire.clickOnFilterBtn();
		log.info("Clicked on Filter button successfully...");
		cmpfire.clickOnSearchBtn(); // this is search button this object coming from campusfiredrillObjects
		log.info("Clicked on Search button successfully...");

	}
}
