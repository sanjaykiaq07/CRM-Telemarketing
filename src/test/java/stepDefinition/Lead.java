package stepDefinition;

import org.openqa.selenium.WebDriver;

import DriverFactory.driverFactory;
import Pages.LeadsPage;
import Pages.Loginpage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.ConfigReader;

public class Lead {
	
	WebDriver driver= driverFactory.getDriver();
	ConfigReader config = new ConfigReader();
	Loginpage page=new Loginpage(driver);
	LeadsPage lp=new LeadsPage(driver);
	
	@Given("User is on CRM panel")
	public void user_is_on_crm_panel() {
	    
	}
	@Then("User should see  Telemarketing Leads heading")
	public void user_should_see_telemarketing_leads_heading() {
	    lp.headingValidation();
	}
	
	@Then("User should see  Daily Call Target section")
	public void user_should_see_daily_call_target_section() {
	    lp.callValidation();
	}
	@Then("User should see  Call Volume Trends section")
	public void user_should_see_call_volume_trends_section() {
	    lp.phoneValidation();
	}
	@Given("User is on the CRM Leads page")
	public void user_is_on_the_crm_leads_page() {
	    lp.TotalLeadValidation();
	}
	@Then("User should see {string} with value {string}")
	public void user_should_see_with_value(String string, String string2) {
	   lp.TotalLeadValidation();
}
	@Given("User is on CRM Leads page")
	public void user_is_on_crm_leads_page() {
	    lp.LeadIdValidation();
	}
	@When("User clicks the {string} tab")
	public void user_clicks_the_tab(String string) {
	    
	}
	@Then("User should see the respective lead section")
	public void user_should_see_the_respective_lead_section() {
	    
	}
	@Given("User is on CRM Lead page")
	public void user_is_on_crm_lead_page() {
	    
	}
	@When("User clicks the refresh button")
	public void user_clicks_the_refresh_button() {
	    lp.RefreshIcon();
	}
	@Then("User should see the lead queue refreshed")
	public void user_should_see_the_lead_queue_refreshed() {
	    lp.RefreshIcon();
	}
	@Given("Users is on CRM Leads page")
	public void users_is_on_crm_leads_page() {
	    
	}
	@Then("User should see a Lead ID")
	public void user_should_see_a_lead_id() {
	   lp.LeadIdValidation();
	}
	@Then("User should see a Customer Name")
	public void user_should_see_a_customer_name() {
	   lp.CustomerNameValidation();
	}
	@Then("User should see Phone")
	public void user_should_see_phone() {
	    lp.phoneValidation();
	}
	@Then("User should see Interest")
	public void user_should_see_interest() {
	   lp.IntersticonValidation();
	}
	@Then("User should see Time")
	public void user_should_see_time() {
	  lp.timeIconValidation();
	}
	@Then("User should see Status")
	public void user_should_see_status() {
	    lp.statusIconValidation();
	}
	@Then("User should see Actions")
	public void user_should_see_actions() {
	   lp.actionIcon();
	}
	@Given("User is in CRM Leads page")
	public void user_is_in_crm_leads_page() {
		lp.TotalLeadValidation();
	    	}
	@Then("User should see the daily call target as {string}")
	public void user_should_see_the_daily_call_target_as(String string) {
		lp.callValidation();
	   	}
	@Then("User should see the quota reached as {string}")
	public void user_should_see_the_quota_reached_as(String string) {
	    
	}
	@Given("User on CRM Lead page")
	public void user_on_crm_lead_page() {
	   
	}
	@When("Users enters the {string} in the lead search field")
	public void users_enters_the_in_the_lead_search_field(String string) {
	    lp.leadvalidation();
	}
	@Then("User should see the {string} message")
	public void user_should_see_the_message(String string) {
	    
	}
	@Given("User at CRM Leads page")
	public void user_at_crm_leads_page() {
	    
	}
	@When("User leaves the lead search field empty")
	public void user_leaves_the_lead_search_field_empty() {
	   
	}
	@Then("User should not see any invalid search error")
	public void user_should_not_see_any_invalid_search_error() {
	    
	}

}
