
package Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;


import utilities.Elementutils;

public class LeadsPage {
	private Elementutils utils;
	private WebDriver driver;
	//@lead
	private By tele=By.xpath("//h1[text()='Telemarketing Leads']");
	private By leads=By.xpath("//p[text()='Total Leads']");
   private By Dailycall=By.xpath("//span[text()='Daily Call Target']");
   private By call=By.xpath("//h2[text()='Call Volume Trends']");
   // @positive
   
   private By totallead=By.xpath("//p[text()='Total Leads']");
   private By LeadsValue=By.xpath("(//p[text()='Total Leads'])//following::p[1]");
   private By FreshLeads=By.xpath("//p[text()='Fresh Leads']");
   private By FreshLeadValue=By.xpath("(//p[text()='Fresh Leads'])//following::p[1]");
   private By FollowupValue=By.xpath("(//p[text()='Follow-Up'])//following::p[1]");
   private By Followup=By.xpath("//p[text()='Follow-Up']");
   private By interstedIcon=By.xpath("//p[text()='Interested']");
   private By interstedValue=By.xpath("(//p[text()='Interested'])//following::p[1]");
   private By noInterstedIcon=By.xpath("//p[text()='No Interested']");
   private By noIntestedValue=By.xpath("(//p[text()='No Interested'])//following::p[1]");
   private By conversionIcon=By.xpath("//p[text()='Conversion']");
   private By conversionValue=By.xpath("(//p[text()='Conversion'])//following::p[1]");
   //positive2
   private By LeadMarketing=By.xpath("//h2[text()='Leads Management']");
   private By filterIcon=By.xpath("(//h2[text()='Leads Management'])//following::button[1]");
   private By LeadId=By.xpath("//button[text()='FRESH LEADS(2)']");
   private By CustomerName=By.xpath("(//h2[text()='Leads Management'])//following::button[3]");
   private By phoneIcon=By.xpath("(//h2[text()='Leads Management'])//following::button[4]");
   private By InterstIcon=By.xpath("(//h2[text()='Leads Management'])//following::button[5]");
   private By timeIcon=By.xpath("(//h2[text()='Leads Management'])//following::button[6]");
   private By statusIcon=By.xpath("(//h2[text()='Leads Management'])//following::button[7]");
   private By actionIcon=By.xpath("(//h2[text()='Leads Management'])//following::button[2]");
   //positive3
   private By RefreshIcon=By.xpath("(//button[@type='button'])[1]");
   
   
  
   
   
   public LeadsPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	
	//lead
   
   }
		
   public void headingValidation() {
	   Assert.assertTrue(utils.isDisplayed(tele),"Telecaller page is notdisplayed");
	   
  }
   public void leadvalidation() {
	   Assert.assertTrue(utils.isDisplayed(leads));
   }
   public void callValidation() {
	   Assert.assertTrue(utils.isDisplayed(Dailycall));
   }
   public void phoneValidation() {
	   Assert.assertTrue(utils.isDisplayed(call));
   }
 //positive
   public void TotalLeadValidation() {
	   Assert.assertTrue(utils.isDisplayed(totallead), "totallead page is not displayed");   
   }
   public void SummarycardValidation(Integer value,String card) {
	  switch(card) {
	  case "Total Leads":
		  Assert.assertEquals(utils.getText(LeadsValue), value);
		  break;
	  case "Fresh Lead":
		  Assert.assertEquals(utils.getText(FreshLeads),value);
		  break;
	  case "Follow-up":
		  Assert.assertEquals(utils.getText(FollowupValue),value);
		  break;
	  case"Intersted":
		  Assert.assertEquals(utils.getText(interstedValue),value);
	  case"No Intersted":
		  Assert.assertEquals(utils.getText(noIntestedValue),value);
	  case"conversionValue":
		  Assert.assertEquals(utils.getText(conversionValue),value);
	  }
	   
	  }
   
   public void CategoryValidation() {
	   Assert.assertTrue(utils.isEnabled(LeadMarketing), "LeadMarketing page is not displayed");
   }
   public void filterValidation() {
	   Assert.assertTrue(utils.isEnabled(filterIcon),"Filtericon page is not displayed");
   }
   public void LeadIdValidation() {
	   Assert.assertTrue(utils.isEnabled(LeadId),"LeadId page is not displayed");
   }
   public void CustomerNameValidation() {
	   Assert.assertTrue(utils.isEnabled(CustomerName),"CustomerName is not displyed");
   }
   public void phoneIconValidation() {
	   Assert.assertTrue(utils.isEnabled(phoneIcon),"phoneIcon is not displayed");
  }
   public void IntersticonValidation() {
	   Assert.assertTrue(utils.isEnabled(InterstIcon),"interstIcon is not displayed");
   }
   public void timeIconValidation() {
	   Assert.assertTrue(utils.isEnabled(timeIcon),"timeIcon is not displayed");
   }
   public void statusIconValidation() {
	   Assert.assertTrue(utils.isEnabled(statusIcon),"statusIcon is not displayed");
   
}
   public void actionIcon() {
	   Assert.assertTrue(utils.isEnabled(actionIcon),"actionIcon is not displayed");
   
}
   public void RefreshIcon() {
	   Assert.assertTrue(utils.isEnabled(RefreshIcon),"RefreshIcon is not displayed");
   }
   
   public void teleValidation() {
	   Assert.assertTrue(utils.isEnabled(tele));
   }
   
   
   
   
   
   
}
   
   
   

