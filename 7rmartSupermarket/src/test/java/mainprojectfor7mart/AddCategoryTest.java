package mainprojectfor7mart;

import java.awt.AWTException;
import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constants.Constant;
import pagefor7rmart.AddCategoryPage;
import pagefor7rmart.LoginPage;
import utilities.ExcelUtility;
import utilities.FileUploadUtility;

public class AddCategoryTest extends BaseClass {

	@Test
	public void verifyByAddingNewCategory() throws AWTException, IOException {
		LoginPage loginpage = new LoginPage(driver);
		String username = ExcelUtility.readStringData(1, 0, "LoginPage");
		String password = ExcelUtility.readStringData(1, 1, "LoginPage");
		loginpage.enterusernamefield(username);
		loginpage.enterpasswordfield(password);
		loginpage.signInButtonClick();
		AddCategoryPage categorypage = new AddCategoryPage(driver);
		categorypage.manageCategorySelection();
		categorypage.newCategoryAdditionSection();
		categorypage.addingCategorySection();
		categorypage.selectGroupSection();
		// categorypage.addingImageSection();
		categorypage.selectImageFile();
		categorypage.savingNewCategory();
		boolean categoryalert = categorypage.verifyIfAddCategoryAlertIsDisplayed();
		Assert.assertTrue(categoryalert, Constant.ADDCATEGORYALERT);
	}
}
