package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.CommonUtils;
import utils.ElementUtils;

public class Accountsucesspage {
	
	WebDriver driver;
	private ElementUtils elementUtils;
	
	// Object
	@FindBy (xpath = "//div[@id='content']/h1")
	private WebElement accountSuccessPageHeading;
	

	public Accountsucesspage(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
		elementUtils = new ElementUtils(driver);
	}
	
	// Actions
	public String retrieveAccountSuccessPageHeading() {
		return elementUtils.getTextFromElement(accountSuccessPageHeading, CommonUtils.explicit_wait_time);
	}
}
