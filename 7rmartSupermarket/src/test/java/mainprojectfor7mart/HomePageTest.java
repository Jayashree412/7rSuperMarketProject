package mainprojectfor7mart;

import org.testng.Assert;
import org.testng.annotations.Test;

import constants.Constant;
import pagefor7rmart.HomePage;
import pagefor7rmart.LoginPage;

public class HomePageTest extends BaseClass {
	public HomePage homepage;// created a reference variable for homepage class

	@Test(retryAnalyzer = retry.RetryMechanism.class, description = "verify retry") // packagename.classname.class
	public void verifylogout() {
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterpasswordfield("fsff");
		homepage = loginpage.signInButtonClick();// assigning that variable to creating a connection with signinbutton
													// since we returned this method as homepage(in loginpage)
		homepage.accountclick().logoutclick();// chaining of methods using the reference variable and calling both
												// methods in home page
		/*
		 * loginpage.signInButtonClick(); HomePage homepage=new HomePage(driver);
		 * //homepage.homepagealert(); homepage.accountclick(); homepage.logoutclick();
		 */
		String expected = "Login | 7rmart supermarket";
		String actual = driver.getTitle();
		Assert.assertEquals(actual, expected, "Logout Failed");
		Assert.assertEquals(actual, expected, Constant.LOGOUTFAILURE);// constant class is provided with error message
																		// mentioned there
	}
}

//assertions-expected result and actual result validation
//chaining of methods--2 classes object are created. only once the driver should be used within a method
//First create the connection within pages via page classes--if moving to another screen return that classname
//then in test class create a connection of methods