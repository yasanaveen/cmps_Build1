package cmpsmodulebuild1.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utills.WaitUtill;

public class GeneratorFillingLogObjects {
	
	private WebDriver driver;
	private WaitUtill waitUtils;
	
	
	public GeneratorFillingLogObjects(WebDriver driver)
	{
		this.driver=driver;
		this.waitUtils=new WaitUtill(driver);
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath="//*[text()='Generator Logs']")
	WebElement generatorLogTab;
	
	@FindBy(xpath="//*[text()='Filling Log']")
	WebElement fillingLogTab;
	
	@FindBy(xpath="//*[contains(@class,'activeFilter__uTl4s')]")
	WebElement filterBtn;
	
	@FindBy(xpath="//*[text()='Search']")
	WebElement clk_searchBtn;
	
	
	
	public void clickOnGeneratorLogTab()
	{
		waitUtils.waitForClickable(generatorLogTab).click();
	}
	
	public void clickOnFilterBtn()
	{
		waitUtils.waitForClickable(filterBtn).click();
		//filterBtn.click();
	}
	
	public void clickOnFillingLogTab()
	{
		waitUtils.waitForClickable(fillingLogTab).click();
	}
	public void clickOnSearchBtn()
	{
		waitUtils.waitForClickable(clk_searchBtn).click();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
