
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
   private By tele=By.xpath("//h1[text()='Telemarketing Leads']");
   private By leads=By.xpath("//p[text()='Total Leads']");
   private By Dailycall=By.xpath("//span[text()='Daily Call Target']");
   private By call=By.xpath("//h2[text()='Call Volume Trends']");
  // private Elementutils utilsElementutils;
   
   
   public LeadsPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	//	el=new ElementUtils(driver);
   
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
 
}
