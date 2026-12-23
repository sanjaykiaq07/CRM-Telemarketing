
package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.Loginpage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.ConfigReader;

public class LoginSteps {
	
	WebDriver driver= driverFactory.getDriver();
	ConfigReader config = new ConfigReader();
	Loginpage page=new Loginpage(driver);

	@Given("User is on CRM login page")
	public void user_is_on_crm_login_page() {
		Assert.assertEquals(driver.getCurrentUrl(), config.getValue("qaurl"));
	}
	@Given("User enters the {string} in email field")
	public void user_enters_the_in_email_field(String string) {
	    page.EnterUsername(string);
	}
	@Given("User enters the {string} in password field")
	public void user_enters_the_in_password_field(String string) {
	    page.EnterPassword(string);
	}
	@When("User clicks the Log In button")
	public void user_clicks_the_log_in_button() {
	    page.ClickLogin();
	}
	@Then("User should navigate to the Dashboard with {string}")
	public void user_should_navigate_to_the_dashboard_with(String string) {
	 //`  Assert.assertTrue("not displayed", page.IsDashboardDisplayed());
	}

@Given("User is on CRM logIn page")
public void user_is_on_crm_log_in_page() {
	Assert.assertEquals(driver.getCurrentUrl(), config.getValue("qaurl"));
}
@Given("User enter the {string} in email field")
public void user_enter_the_in_email_field(String string) {
   page.EnterUsername(string);
}
@Given("User enter the {string} in password field")
public void user_enter_the_in_password_field(String string) {
    page.EnterPassword(string);
}
@When("User click the Log In button")
public void user_click_the_log_in_button() {
    page.ClickLogin();
}
@Then("User should remain on the login page with {string}")
public void user_should_remain_on_the_login_page_with(String string) {
	 page.IsDashboardDisplayed();
}
}
