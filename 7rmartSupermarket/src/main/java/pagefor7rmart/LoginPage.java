
package pagefor7rmart;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	public WebDriver driver;

	public LoginPage(WebDriver driver) {
		super();
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@name='username']")
	WebElement userName;
	@FindBy(xpath = "//input[@name='password']")
	WebElement password;
	@FindBy(xpath = "//button[@type='submit']")
	WebElement signIn;
	@FindBy(xpath = "//p[text()='Dashboard']")
	WebElement dashBoardicon;// adding assertion.Identifying this element in homepage and Boolean method is
								// created
	@FindBy(xpath = "//div[@class='alert alert-danger alert-dismissible']")
	WebElement alertForIncorrectCredentials;

	public LoginPage enterusernamefield(String usernameField)// changing from void to loginpage since this doesn't
																// navigates to another page
	{
		userName.sendKeys(usernameField);
		return this;

	}

	public LoginPage enterpasswordfield(String passwordField)// changing from void to loginpage since this doesn't
																// navigates to another page
	{
		password.sendKeys(passwordField);
		return this;
	}

	public HomePage signInButtonClick()// creating a connection since after clicking Sign in it navigates to homepage
	{
		signIn.click();
		return new HomePage(driver);
	}

	public boolean isHomePageIsDisplayed()// Boolean method to check whether the value is present or not
	{
		return dashBoardicon.isDisplayed();
	}

	public boolean isErrorDisplayedForIncorrectPassword() {
		return alertForIncorrectCredentials.isDisplayed();
	}

}
