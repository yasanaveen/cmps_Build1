package cmpsmodulebuild1.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utills.WaitUtill;

public class CampusModuleDailyElectricityLog {

	private WaitUtill waitUtils;
	private WebDriver driver;

	public CampusModuleDailyElectricityLog(WebDriver driver) {
		this.driver = driver;
		this.waitUtils = new WaitUtill(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "(//*[contains(@class,'list__X45YQ')])[6]")
	WebElement clk_campus;

	@FindBy(xpath = "//*[contains(@class,'__rA0Cm ')]")
	WebElement clk_campusRecordscard;
	
	@FindBy(xpath = "//*[@title='Edit']")
	WebElement clk_editBtn;
	
	@FindBy(xpath = "//*[@name='remarks']")
	WebElement enter_remarks;

	@FindBy(xpath = "(//*[contains(@class,'Button_primary__W2cby')])[2]")
	WebElement clk_saveBtn;
	
	@FindBy(xpath = "//*[contains(@class,'__fmbHu')]")
	WebElement clk_backtolist;
	
	
	public void clickOnCampusModule() {
		// waitUtils.waitForClickable(clk_campus);
		clk_campus.click();
	}

	public void clickOnCampusRecordsCard() {
		waitUtils.waitForClickable(clk_campusRecordscard).click();
	}
	
	public void clickOnEditBtn() {
		waitUtils.waitForClickable(clk_editBtn).click();
	}
	
	public void enterRemarks(String remarks) {
		waitUtils.waitForVisibility(enter_remarks).sendKeys(remarks);
	}
	
	public void clickOnSaveBtn() {
		waitUtils.waitForClickable(clk_saveBtn).click();
	}
	
	public void clickOnBackToList() {
		waitUtils.waitForClickable(clk_backtolist).click();
	}
	
	
	
	
	
	
	
	

}
