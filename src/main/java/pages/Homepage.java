package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.CommonUtils;
import utils.ElementUtils;

public class Homepage {
	
	WebDriver driver;
	private ElementUtils elementUtils;
	
	// Objects
	@FindBy (xpath = "//span[text()='My Account']")
	private WebElement myAccountDropMenu;
		
	@FindBy (linkText = "Login")
	private WebElement LoginOption;

	@FindBy (linkText = "Register")
	private WebElement registerOption;
		
	@FindBy (name="search")
	private WebElement searchBoxField;
		
	@FindBy (xpath="//button[contains(@class,'btn-default')]")
	private WebElement searchButton;
		
	public Homepage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		elementUtils = new ElementUtils(driver);
	}
	
	// Actions
	public Searchpage clickonSearchButton() {
		elementUtils.clickOnElement(searchButton, CommonUtils.explicit_wait_time);
		return new Searchpage(driver);
	}
	
	public void enterProductInSearchBox(String productText) {
		elementUtils.typeTextIntoElement(searchBoxField, productText, CommonUtils.explicit_wait_time);
	}
	
	public void clickOnMyAccount() {
		elementUtils.clickOnElement(myAccountDropMenu, CommonUtils.explicit_wait_time);
	}
		
	public Loginpage selectLoginOption() {
		elementUtils.clickOnElement(LoginOption, CommonUtils.explicit_wait_time);
		return new Loginpage(driver);
	}
		
	public Registerpage selectRegisterOption() {
		elementUtils.clickOnElement(registerOption, CommonUtils.explicit_wait_time);
		return new Registerpage(driver);
	}
}
