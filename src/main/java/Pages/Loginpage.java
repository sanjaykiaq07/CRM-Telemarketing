
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

import utilities.Elementutils;



public class Loginpage {
	
	private By LoginLogo = By.xpath("//*[@class='login_logo']");
	private By Username = By.name("email");
	private By Password = By.name("password");
	private By LoginBtn= By.xpath("//button[text()='Log In']");
	private By Dashboard = By.xpath("//h1[normalize-space()='Telemarketing Dashboard']");
	private Elementutils utils;

	public Loginpage( WebDriver driver) {
			this.utils= new Elementutils(driver);
	}
	public boolean isLoginpageDisplayed() {
		return utils.isDisplayed(LoginLogo);
	}

	public void EnterUsername(String username) {
		utils.sendKeys(Username, username);
	}
		public void EnterPassword(String password) {
			utils.sendKeys(Password, password);
		}
		public void ClickLogin() {
			utils.click(LoginBtn);
		}

		public boolean IsDashboardDisplayed() {
			return utils.isDisplayed(Dashboard);
		}
	}

