package mainprojectfor7mart;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import constants.Constant;
import pagefor7rmart.HomePage;
import pagefor7rmart.LoginPage;
import pagefor7rmart.ManageNewsPage;
import utilities.ExcelUtility;

public class ManageNewsPageTest extends BaseClass {
	public HomePage homepage;
	public ManageNewsPage managenews;

	@DataProvider(name = "News and credentials")
	public Object[][] newsMessage() {
		return new Object[][] { { "admin", "admin", "Hello, How are you?" } };
	}

	@Test(dataProvider = "News and credentials")
	public void verifyByAddingNewNews(String userName, String passWord, String news) throws IOException {
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterusernamefield(userName);
		loginpage.enterpasswordfield(passWord);
		homepage = loginpage.signInButtonClick();
		managenews = homepage.manageNewsSection();
		managenews = managenews.addNewNews().enterNewNews(news).savingNews();
		/*
		 * loginpage.signInButtonClick(); ManageNewsPage managenews=new
		 * ManageNewsPage(driver); managenews.manageNewsSection();
		 * managenews.addNewNews(); managenews.enterNewNews(); managenews.savingNews();
		 */
		boolean isalertdisplayed = managenews.isNewsaddedSuccessfully();
		Assert.assertEquals(isalertdisplayed, Constant.ALERTDISPLAYEDFORMANAGENEWS);

	}

}
