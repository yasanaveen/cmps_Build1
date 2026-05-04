package cmpsmodulebuild1.testclass;

import org.testng.annotations.Test;

import cmpsmodulebuild1.pageObjects.CampusMainFireDrillPageOjects;
import cmpsmodulebuild1.pageObjects.CampusModuleDailyElectricityLog;
import cmpsmodulebuild1.pageObjects.CleaningObjects;
import cmpsmodulebuild1.pageObjects.GeneratorCheckObjects;
import cmpsmodulebuild1.pageObjects.LoginPageObjects;

public class TC0005GeneratorCheckTestclass extends BaseClass {
	
	@Test
	public void GeneratorCheckTest() throws InterruptedException {
		
		System.out.println("************ started TC_0005GeneratorCheckTestclass ***********");
		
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
		Thread.sleep(2000);
		cmpfire.clickOnFilterBtn();
		log.info("Clicked on Filter button successfully...");
		
		CleaningObjects cln = new CleaningObjects(driver);
		cln.clickOnMaintenanceTypeDropdown();
		log.info("click on maintanance dpdown...");
		
		GeneratorCheckObjects gen = new GeneratorCheckObjects(driver);
		gen.selectGeneratorCheckOptionFromDropdown();
		log.info("selected Generator Check option successfully...");
		
		cmpfire.clickOnSearchBtn(); //this is search button this object coming from campusfiredrillObjects
		log.info("Clicked on Search button successfully...");
		
		
		
		

}
}
