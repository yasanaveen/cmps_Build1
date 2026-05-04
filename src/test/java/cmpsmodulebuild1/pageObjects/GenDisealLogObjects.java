package cmpsmodulebuild1.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utills.WaitUtill;

public class GenDisealLogObjects {

	private WebDriver driver;
	private WaitUtill waitUtils;

	public GenDisealLogObjects(WebDriver driver) {
		this.driver = driver;
		this.waitUtils = new WaitUtill(driver);
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//*[text()='Generator Logs']")
	WebElement generatorLogTab;

	@FindBy(xpath = "//*[contains(@class,'activeFilter__uTl4s')]")
	WebElement filterBtn;

	@FindBy(xpath = "//*[text()='Diesel Log']")
	WebElement dieselLogTab;

	@FindBy(xpath = "//*[text()='Search']")
	WebElement clk_searchBtn;

	public void clickOnGeneratorLogTab() throws InterruptedException {
		waitUtils.waitForClickable(generatorLogTab).click();
		Thread.sleep(2000);
	}

	public void clickOnFilterBtn() {
		waitUtils.waitForClickable(filterBtn).click();
		// filterBtn.click();
		// waitUtils.visibilityOfElementLocated(filterBtn).click();
	}

	public void clickOnDieselLogTab() {
		waitUtils.waitForClickable(dieselLogTab).click();
	}

	public void clickOnSearchBtn() {
		waitUtils.waitForClickable(clk_searchBtn).click();
	}

}
