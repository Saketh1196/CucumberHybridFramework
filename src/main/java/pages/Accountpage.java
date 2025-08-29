package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.CommonUtils;
import utils.ElementUtils;

public class Accountpage {
	
	WebDriver driver;
	private ElementUtils elementUtils;
	
	// Objects
	@FindBy (linkText= "Edit your account information")
	private WebElement editYourAccountInformation;
	
	public Accountpage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		elementUtils = new ElementUtils(driver);
	}
	
	// Actions
	public boolean getDisplayStatusOfAccountInformation() {
		return elementUtils.displayStatusofElement(editYourAccountInformation, CommonUtils.explicit_wait_time);
	}

}
