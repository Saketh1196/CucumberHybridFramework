package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.CommonUtils;
import utils.ElementUtils;

public class Loginpage {
	
	WebDriver driver;
	private ElementUtils elementUtils;
	
	// Objects
	@FindBy (id="input-email")
	private WebElement emailAddressField;
	
	@FindBy (id="input-password")
	private WebElement passwordField;
	
	@FindBy (xpath="//input[@value='Login']")
	private WebElement loginButton;
	
	@FindBy (xpath = "//div[contains(@class,'alert-dismissible')]")
	private WebElement emailPasswordNotMatchingWarning;
	
	public Loginpage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		elementUtils = new ElementUtils(driver);
	}
	
	// Actions
	public void emailAddress(String emailText) {
		elementUtils.typeTextIntoElement(emailAddressField, emailText, CommonUtils.explicit_wait_time);
	}
	
	public void enterPassword(String passwordText) {
		elementUtils.typeTextIntoElement(passwordField, passwordText, CommonUtils.explicit_wait_time);
	}
	
	public Accountpage clickOnLoginButton() {
		elementUtils.clickOnElement(loginButton, CommonUtils.explicit_wait_time);
		return new Accountpage(driver);
	}
	
	public String retrieveEmailPasswordNotWarningMessageText() {
		return elementUtils.getTextFromElement(emailPasswordNotMatchingWarning, CommonUtils.explicit_wait_time);
	}

}
