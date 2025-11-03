package mainprojectfor7mart;

import java.awt.AWTException;

import org.testng.annotations.Test;

import constants.Constant;
import pagefor7rmart.AddCategoryPage;
import pagefor7rmart.LoginPage;
import utilities.FileUploadUtility;

public class AddCategoryTest extends BaseClass
{
	
  @Test
  public void verifyByAddingNewCategory() throws AWTException 
  {
	  LoginPage loginpage=new LoginPage(driver);
	  loginpage.enterusernamefield("admin");
	  loginpage.enterpasswordfield("admin");
	  loginpage.signInButtonClick();
	  AddCategoryPage categorypage=new AddCategoryPage(driver);
	  categorypage.manageCategorySelection();
	  categorypage.newCategoryAdditionSection();
	  categorypage.addingCategorySection();
	  categorypage.selectGroupSection();
	  //categorypage.addingImageSection();
	  categorypage.selectImageFile();
	  categorypage.savingNewCategory();
  }
}
