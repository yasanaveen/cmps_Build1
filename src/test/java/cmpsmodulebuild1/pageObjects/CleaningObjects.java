package cmpsmodulebuild1.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utills.WaitUtill;

public class CleaningObjects {
	
	
	private WebDriver driver;
	private WaitUtill waitUtils;
	
	public CleaningObjects(WebDriver driver)
	{
		this.driver=driver;
		this.waitUtils=new WaitUtill(driver);
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="//*[@name='maintenanceTypeId']")
	WebElement clk_maintenanceTypedpdown;
	@FindBy(xpath="//*[text()='CLEANING']")
	WebElement cleaningOption_select;
	
	
	
	public void clickOnMaintenanceTypeDropdown()
	{
		waitUtils.waitForClickable(clk_maintenanceTypedpdown).click();
		
	}
	
	public void selectCleaningOption()
	{
		waitUtils.waitForClickable(cleaningOption_select).click();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
