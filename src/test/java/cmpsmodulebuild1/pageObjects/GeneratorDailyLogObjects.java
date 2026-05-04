package cmpsmodulebuild1.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utills.WaitUtill;

public class GeneratorDailyLogObjects {
	
	private WebDriver driver;
	private WaitUtill waitUtils;
	
	public GeneratorDailyLogObjects(WebDriver driver)
	{
		this.driver=driver;
		this.waitUtils=new WaitUtill(driver);
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath="//*[text()='Generator Logs']")
	WebElement generatorLogTab;
	
	
	public void clickOnGeneratorLogTab()
	{
		waitUtils.waitForClickable(generatorLogTab).click();
	}
	
	
	
	
	
	
	
	
	
	
	
	

}
