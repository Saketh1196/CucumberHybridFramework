package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.CommonUtils;
import utils.ElementUtils;

public class Registerpage {
	
	WebDriver driver;
	private ElementUtils elementUtils;
	// Objects
	
	@FindBy(id = "input-firstname")
	private WebElement firstNameField;

	@FindBy(id = "input-lastname")
	private WebElement lastNameField;

	@FindBy(id = "input-email")
	private WebElement emailAddressField;

	@FindBy(id = "input-telephone")
	private WebElement TelephoneField;

	@FindBy(id = "input-password")
	private WebElement PasswordField;

	@FindBy(id = "input-confirm")
	private WebElement ConfirmField;

	@FindBy(name = "agree")
	private WebElement AgreeField;

	@FindBy(xpath = "//input[@value='Continue']")
	private WebElement ContinueField;

	@FindBy(xpath = "//input[@name='newsletter'][@value='1']")
	private WebElement SubscribeField;

	@FindBy(xpath = "//div[contains(@class,'alert-dismissible')]")
	private WebElement duplicateEmailAddressWarning;

	@FindBy(xpath = "//div[contains(@class,'alert-dismissible')]")
	private WebElement PrivacyPolicyWarning;

	@FindBy(xpath = "//input[@id='input-firstname']/following-sibling::div")
	private WebElement firstNameWarning;

	@FindBy(xpath = "//input[@id='input-lastname']/following-sibling::div")
	private WebElement lastNameWarning;

	@FindBy(xpath = "//input[@id='input-email']/following-sibling::div")
	private WebElement emailAddressWarning;

	@FindBy(xpath = "//input[@id='input-telephone']/following-sibling::div")
	private WebElement telephoneWarning;

	@FindBy(xpath = "//input[@id='input-password']/following-sibling::div")
	private WebElement passwordWarning;

	public Registerpage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		elementUtils = new ElementUtils(driver);
	}
	
	// Actions
	public void enterFirstName(String FirstName) {
		elementUtils.typeTextIntoElement(firstNameField, FirstName, CommonUtils.explicit_wait_time);
	}

	public void enterLastName(String LastName) {
		elementUtils.typeTextIntoElement(lastNameField, LastName, CommonUtils.explicit_wait_time);
	}

	public void enterEmailAddress(String EmailAddress) {
		elementUtils.typeTextIntoElement(emailAddressField, EmailAddress, CommonUtils.explicit_wait_time);
	}

	public void enterTelephone(String Telephone) {
		elementUtils.typeTextIntoElement(TelephoneField, Telephone, CommonUtils.explicit_wait_time);
	}

	public void enterPassword(String Password) {
		elementUtils.typeTextIntoElement(PasswordField, Password, CommonUtils.explicit_wait_time);
	}

	public void enterConfirmPassword(String ConfirmPassword) {
		elementUtils.typeTextIntoElement(ConfirmField, ConfirmPassword, CommonUtils.explicit_wait_time);
	}

	public void enterAgreeOption() {
		elementUtils.clickOnElement(AgreeField, CommonUtils.explicit_wait_time);
	}

	public Accountsucesspage enterContinueOption() {
		elementUtils.clickOnElement(ContinueField, CommonUtils.explicit_wait_time);
		return new Accountsucesspage(driver);
	}

	public void enterSubscribeOption() {
		elementUtils.clickOnElement(SubscribeField, CommonUtils.explicit_wait_time);
	}

	public String retrieveDuplicateEmailAddressWarning() {
		return elementUtils.getTextFromElement(duplicateEmailAddressWarning, CommonUtils.explicit_wait_time);
	}

	public String retrievePrivacyPolicyWarning() {
		return elementUtils.getTextFromElement(PrivacyPolicyWarning, CommonUtils.explicit_wait_time);
	}

	public String retrieveFirstNameWarning() {
		return elementUtils.getTextFromElement(firstNameWarning, CommonUtils.explicit_wait_time);
	}

	public String retrieveLastNameWarning() {
		return elementUtils.getTextFromElement(lastNameWarning, CommonUtils.explicit_wait_time);
	}

	public String retrieveEmailWarning() {
		return elementUtils.getTextFromElement(emailAddressWarning, CommonUtils.explicit_wait_time);
	}

	public String retrieveTelephoneWarning() {
		return elementUtils.getTextFromElement(telephoneWarning, CommonUtils.explicit_wait_time);
	}

	public String retrievePasswordWarning() {
		return elementUtils.getTextFromElement(passwordWarning, CommonUtils.explicit_wait_time);
	}

}
