package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.CommonUtils;
import utils.ElementUtils;

public class Searchpage {
	
	WebDriver driver;
	private ElementUtils elementUtils;
	//Objects
	@FindBy (linkText="HP LP3065")
	private WebElement ValidHPproduct;
	
	@FindBy (xpath = "//div[@id='content']/h2/following-sibling::p")
	private WebElement noProductMessage;
	

	public Searchpage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		elementUtils = new ElementUtils(driver);
	}
	
	// Actions
	public boolean displayStatusOfProduct() {
		return elementUtils.displayStatusofElement(ValidHPproduct, CommonUtils.explicit_wait_time);
	}
	
	public String retrieveNoProductMessageText() {
		return elementUtils.getTextFromElement(noProductMessage, CommonUtils.explicit_wait_time);
	}


}
