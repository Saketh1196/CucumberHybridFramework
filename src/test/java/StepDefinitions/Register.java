package StepDefinitions;

import java.util.Map;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import factory.DriverFactory;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import pages.Accountsucesspage;
import pages.Homepage;
import pages.Registerpage;
import utils.CommonUtils;

public class Register {
	
	WebDriver driver;
	private Registerpage registerpage;
	private Accountsucesspage accountsuccesspage;
	private CommonUtils commonUtils;
	
	@Given("User navigates to register account page")
	public void user_navigates_to_register_account_page() {
		driver = DriverFactory.getDriver();
		Homepage homepage = new Homepage(driver);
		homepage.clickOnMyAccount();
		registerpage = homepage.selectRegisterOption();
	}

	@When("User enters the details into below fields")
	public void user_enters_the_details_into_below_fields(DataTable dataTable) {
		Map<String, String> dataMap =dataTable.asMap(String.class, String.class);
		commonUtils = new CommonUtils();
		registerpage.enterFirstName(dataMap.get("firstName"));
		registerpage.enterLastName(dataMap.get("lastName"));
		registerpage.enterEmailAddress(commonUtils.getEmailWithTimeStamp());
		registerpage.enterTelephone(dataMap.get("telephone"));
		registerpage.enterPassword(dataMap.get("password"));
		registerpage.enterConfirmPassword(dataMap.get("password"));
	}
	
	@When("User enters the details into below fields with duplicate email")
	public void user_enters_the_details_into_below_fields_with_duplicate_email(DataTable dataTable) {
		Map<String, String> dataMap =dataTable.asMap(String.class, String.class);
		
		registerpage.enterFirstName(dataMap.get("firstName"));
		registerpage.enterLastName(dataMap.get("lastName"));
		registerpage.enterEmailAddress(dataMap.get("email"));
		registerpage.enterTelephone(dataMap.get("telephone"));
		registerpage.enterPassword(dataMap.get("password"));
		registerpage.enterConfirmPassword(dataMap.get("password"));
	}

	@And("User selects privacy policy")
	public void user_selects_privacy_policy() {
		registerpage.enterAgreeOption();
	}

	@And("User clicks on continue button")
	public void user_clicks_on_continue_button() {
		accountsuccesspage = registerpage.enterContinueOption();
	}

	@Then("User account should get created successfully")
	public void user_account_should_get_created_successfully() {
		Assert.assertEquals("Your Account Has Been Created!", accountsuccesspage.retrieveAccountSuccessPageHeading());
	}

	@And("User selects Yes for Newsletter")
	public void user_selects_yes_for_newsletter() {
		registerpage.enterSubscribeOption();
	}
	
	@Then("User should get a proper warning about duplicate email")
	public void user_should_get_a_proper_warning_about_duplicate_email() {
		Assert.assertEquals("Warning: E-Mail Address is already registered!", registerpage.retrieveDuplicateEmailAddressWarning());
	}

	@When("User dont enter any details into fields")
	public void user_dont_enter_any_details_into_fields() {
		
	}

	@Then("User should get proper warning messages for every mandatory field")
	public void user_should_get_proper_warning_messages_for_every_mandatory_field() {
		Assert.assertTrue(registerpage.retrievePrivacyPolicyWarning().contains("Warning: You must agree to the Privacy Policy!"));
		Assert.assertEquals("First Name must be between 1 and 32 characters!",registerpage.retrieveFirstNameWarning());
		Assert.assertEquals("Last Name must be between 1 and 32 characters!",registerpage.retrieveLastNameWarning());
		Assert.assertEquals("E-Mail Address does not appear to be valid!",registerpage.retrieveEmailWarning());
		Assert.assertEquals("Telephone must be between 3 and 32 characters!",registerpage.retrieveTelephoneWarning());
		Assert.assertEquals("Password must be between 4 and 20 characters!",registerpage.retrievePasswordWarning());
	}
}
