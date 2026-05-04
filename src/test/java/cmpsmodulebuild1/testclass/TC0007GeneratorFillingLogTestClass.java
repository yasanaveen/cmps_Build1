package cmpsmodulebuild1.testclass;

import org.testng.annotations.Test;

import cmpsmodulebuild1.pageObjects.CampusMainFireDrillPageOjects;
import cmpsmodulebuild1.pageObjects.CampusModuleDailyElectricityLog;
import cmpsmodulebuild1.pageObjects.GeneratorDailyLogObjects;
import cmpsmodulebuild1.pageObjects.GeneratorFillingLogObjects;
import cmpsmodulebuild1.pageObjects.LoginPageObjects;

public class TC0007GeneratorFillingLogTestClass extends BaseClass {

	

	@Test
	public void GeneratorFillingLogTest() throws InterruptedException {
		System.out.println("************ started TC_0007GeneratorFillingLogTestClass ***********");

		LoginPageObjects lp = new LoginPageObjects(driver);
		lp.setuserNameAndPassword("mohanr@test.com", "123123");
		log.info("Entered username and password");
		log.info("Clicking on login button");
		// lp.logout();
		log.info("Logged out successfully...");

		CampusModuleDailyElectricityLog cmp = new CampusModuleDailyElectricityLog(driver); // campus module daily electricity log page object
		cmp.clickOnCampusModule();
		log.info("Clicked on Campus module successfully...");
		cmp.clickOnCampusRecordsCard();
		log.info("Clicked on Campus Records card successfully...");
		
		GeneratorFillingLogObjects genfill = new GeneratorFillingLogObjects(driver);
		genfill.clickOnGeneratorLogTab();
		log.info("Clicked on Generator Filling Log tab successfully...");
		genfill.clickOnFilterBtn();
		log.info("Clicked on Filter button successfully...");
		genfill.clickOnFillingLogTab();
		log.info("Clicked on Generator Filling Log tab successfully...");
		genfill.clickOnSearchBtn();
		log.info("Clicked on Search button successfully...");
		

		

	}

}
