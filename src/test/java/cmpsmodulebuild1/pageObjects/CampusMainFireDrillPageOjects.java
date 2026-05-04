package cmpsmodulebuild1.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utills.WaitUtill;

public class CampusMainFireDrillPageOjects {
	
	private WebDriver driver;
	private WaitUtill waitUtils;
	
	
	public CampusMainFireDrillPageOjects(WebDriver driver)
	{
		this.driver=driver;
		this.waitUtils=new WaitUtill(driver);
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="//*[contains(text(),'Campus Maintainance')]")
	WebElement clk_campusMaintanance;
	
	@FindBy(xpath="//*[contains(@class,'activeFilter__uTl4s')]")
	WebElement filter_btn;
	
	@FindBy(xpath="(//*[contains(@class,'wrapper__8-i1W')])[1]")
	WebElement search_btn;
	
	
	
	
	
	public void clickOnCampusMaintanance()
	{
		//waitUtils.waitForClickable(clk_campusMaintanance).click();
		clk_campusMaintanance.click();
	}
	
	public void clickOnFilterBtn()
	{
		
		waitUtils.visibilityOfElementLocated(filter_btn).click();
		
	}
	public void clickOnSearchBtn()
	{
		//waitUtils.waitForClickable(search_btn).click();
		search_btn.click();
	}
	
	
	
	
	

}
