package StepDefinitions;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import factory.DriverFactory;
import io.cucumber.java.en.*;
import pages.Accountpage;
import pages.Homepage;
import pages.Loginpage;
import utils.CommonUtils;

public class Login {
	
	WebDriver driver;
	private Loginpage loginpage;
	private Accountpage accountpage;
	private CommonUtils commonUtils;
	
	@Given("user navigates to login page")
	public void user_navigates_to_login_page() {
		driver = DriverFactory.getDriver();
		Homepage homepage = new Homepage(driver);
		homepage.clickOnMyAccount();
		loginpage = homepage.selectLoginOption();
	}
	
	// instead of {string}, (.+) is used along with '^....$'
	@When("^user enters valid email address (.+) into email field$")
	public void user_enters_valid_email_address_into_email_field(String emailText) {
		loginpage.emailAddress(emailText);
	}

	// instead of {string}, (.+) is used along with '^....$'
	@And("^user enters valid password (.+) into password field$")
	public void user_enters_valid_password_into_password_field(String passwordText) {
		loginpage.enterPassword(passwordText);
	}

	@And("user clicks on login button")
	public void user_clicks_on_login_button() {
		accountpage = loginpage.clickOnLoginButton();
	}

	@Then("user should get successfully logged in")
	public void user_should_get_successfully_logged_in() {
		Assert.assertTrue(accountpage.getDisplayStatusOfAccountInformation());
	}

	@When("user enters invalid email address into email field")
	public void user_enters_invalid_email_address_into_email_field() {
		commonUtils = new CommonUtils();
		loginpage.emailAddress(commonUtils.getEmailWithTimeStamp());
	}

	@And("user enters invalid password {string} into password field")
	public void user_enters_invalid_password_into_password_field(String InvalidpasswordText) {
		loginpage.enterPassword(InvalidpasswordText);
	}

	@Then("user should get a warning message about credentials mismatch")
	public void user_should_get_a_warning_message_about_credentials_mismatch() {
		Assert.assertTrue(loginpage.retrieveEmailPasswordNotWarningMessageText().contains("Warning: No match for E-Mail Address and/or Password."));
	}

	@When("user dont enter any email address into email field")
	public void user_dont_enter_any_email_address_into_email_field() {
		loginpage.emailAddress("");
	}

	@And("user dont enter password into password field")
	public void user_dont_enter_password_into_password_field() {
		loginpage.enterPassword("");
	}
}
