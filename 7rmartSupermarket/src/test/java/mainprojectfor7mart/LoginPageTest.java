package mainprojectfor7mart;

import static org.testng.Assert.assertEquals;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import constants.Constant;
import pagefor7rmart.LoginPage;
import utilities.ExcelUtility;

public class LoginPageTest extends BaseClass {
	@Test(groups = { "Smoke" })
	public void verifyValidCredentials() throws IOException {
		LoginPage loginpage = new LoginPage(driver);
		String username = ExcelUtility.readStringData(1, 0, "LoginPage");
		String password = ExcelUtility.readStringData(1, 1, "LoginPage");
		loginpage.enterusernamefield(username);
		loginpage.enterpasswordfield(password);
		loginpage.signInButtonClick();
		boolean isHomePage = loginpage.isHomePageIsDisplayed();// return type same as assertion. objectname.methodname
																// written for assertion
		Assert.assertTrue(isHomePage, "Home page is not displayed");// error message not displayed in console only in
																	// report
		Assert.assertTrue(isHomePage, Constant.ERRORLOGIN);// constant class with error message is provided here
	}

	@Test
	public void invalidPassword() {
		LoginPage loginpagetwo = new LoginPage(driver);
		loginpagetwo.enterusernamefield("admin");
		loginpagetwo.enterpasswordfield("adsfef");
		loginpagetwo.signInButtonClick();
		boolean alertdisplayed = loginpagetwo.isErrorDisplayedForIncorrectPassword();
		Assert.assertTrue(alertdisplayed, Constant.INCORRECTCREDENTIALS);
	}

	@Test(description = "Verify using Invalid Username", groups = { "Smoke" })
	@Parameters({ "username", "password" }) // why did we provide like that in curly braces--it is to added multiple
											// sets of parameters
	public void invalidUsername(String username, String password) {
		LoginPage loginpagethree = new LoginPage(driver);
		loginpagethree.enterusernamefield(username);
		loginpagethree.enterpasswordfield(password);
		loginpagethree.signInButtonClick();
		boolean alertdisplayed = loginpagethree.isErrorDisplayedForIncorrectPassword();
		Assert.assertTrue(alertdisplayed, Constant.INCORRECTCREDENTIALS);
	}

	@Test(dataProvider = "invalidcredentials")
	public void verifyInvalidCredentials(String userName, String password) {
		LoginPage loginpageone = new LoginPage(driver);
		loginpageone.enterusernamefield(userName);
		loginpageone.enterpasswordfield(password);
		loginpageone.signInButtonClick();
		boolean alertdisplayed = loginpageone.isErrorDisplayedForIncorrectPassword();
		Assert.assertTrue(alertdisplayed, Constant.INCORRECTCREDENTIALS);
	}

	@DataProvider(name = "invalidcredentials")
	public Object incorrectcredentials()// where it's returning to
	{
		Object credentials[][] = { { "ahhhf", "adrer" } };// this is not working am unable to pass the incorrect
															// username
		return credentials;
	}
}
//soft assertion and hard assertion.
//we use hard assertion-we check with methods.(classname.methodname)
//soft assertion-We should be creating a method separately and then create an object for that
//Assertions always written inside Test class