package mainprojectfor7mart;

import java.io.IOException;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.github.javafaker.Faker;
import constants.Constant;
import pagefor7rmart.AdminUsersPage;
import pagefor7rmart.HomePage;
import pagefor7rmart.LoginPage;
import utilities.ExcelUtility;
import utilities.FakerUtility;

public class AdminUsersTest extends BaseClass {
	public HomePage homepage;
	public AdminUsersPage adminuserpage;

	@Test
	public void verifyAddingUsers() throws IOException {
		LoginPage loginpage = new LoginPage(driver);
		String username = ExcelUtility.readStringData(1, 0, "LoginPage");
		String password = ExcelUtility.readStringData(1, 1, "LoginPage");
		loginpage.enterusernamefield(username);
		loginpage.enterpasswordfield(password);
		homepage = loginpage.signInButtonClick();
		adminuserpage = homepage.adminUsers();
		String userName = FakerUtility.getFirstName();
		String passWord = FakerUtility.getPassword();
		adminuserpage.newUserAdding().username(userName).password(passWord).typeSelectionOne().savinAdminDetails();
		/*
		 * loginpage.signInButtonClick(); AdminUsersPage adminpageadd=new
		 * AdminUsersPage(driver); adminpageadd.adminUsers();
		 * adminpageadd.newUserAdding(); String user=ExcelUtility.readStringData(1, 0,
		 * "Adminaddingusers"); String pass=ExcelUtility.readStringData(1, 1,
		 * "Adminaddingusers"); adminpageadd.username(user);
		 * adminpageadd.password(pass); adminpageadd.typeSelectionOne();
		 * adminpageadd.savinAdminDetails();
		 */
		boolean useradded = adminuserpage.isAlertDisplayedForExistingUser();
		Assert.assertTrue(useradded, Constant.ALERTDISPLAYEDASEXISTINGUSER);
		// ADMIN SEARCH METHODS//
		/*
		 * adminpageadd.searchAdmin(); adminpageadd.adminSearchButtonClick();
		 * adminpageadd.searchtypeThree(); adminpageadd.searchAdminButton();
		 */
	}
}
