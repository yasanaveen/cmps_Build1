package cmpsmodulebuild1.pageObjects;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utills.WaitUtill;

public class GeneratorCheckObjects {
	
	private WebDriver driver;
	private WaitUtill waitUtils;
	
	public GeneratorCheckObjects(WebDriver driver)
	{
		this.driver=driver;
		this.waitUtils=new WaitUtill(driver);
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath="//*[text()='GENERATOR CHECK']")
	WebElement select_generatorCheckOptionFromDpdown;
	
	
	public void selectGeneratorCheckOptionFromDropdown()
	{
		waitUtils.waitForClickable(select_generatorCheckOptionFromDpdown).click();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
