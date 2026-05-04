package cmpsmodulebuild1.testclass;

import org.testng.annotations.Test;

import cmpsmodulebuild1.pageObjects.CampusModuleDailyElectricityLog;
import cmpsmodulebuild1.pageObjects.GenDisealLogObjects;
import cmpsmodulebuild1.pageObjects.LoginPageObjects;

public class TC0008GenDiesealLogTestClass extends BaseClass {

	@Test
	public void GeneratorDieselLogTest() throws InterruptedException {
		System.out.println("************ started TC_0008GenDiesealLogTestClass ***********");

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
		
		
		GenDisealLogObjects genDiesel = new GenDisealLogObjects(driver);
		genDiesel.clickOnGeneratorLogTab();
		log.info("Clicked on Generator  Log tab successfully...");
		genDiesel.clickOnFilterBtn();
		log.info("Clicked on Filter button successfully...");
		genDiesel.clickOnDieselLogTab();
		log.info("Clicked on Generator Diesel Log tab successfully...");
		genDiesel.clickOnSearchBtn();
		log.info("Clicked on Search button successfully...");
		

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
}
