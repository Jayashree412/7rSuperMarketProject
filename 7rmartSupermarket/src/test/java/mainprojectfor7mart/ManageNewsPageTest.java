package mainprojectfor7mart;

import org.testng.Assert;
import org.testng.annotations.Test;

import constants.Constant;
import pagefor7rmart.HomePage;
import pagefor7rmart.LoginPage;
import pagefor7rmart.ManageNewsPage;

public class ManageNewsPageTest extends BaseClass
{
	public HomePage homepage;
	public ManageNewsPage managenews;
	
  @Test
  public void verifyByAddingNewNews() 
  {
	  LoginPage loginpage=new LoginPage(driver);
	  loginpage.enterusernamefield("admin");
	  loginpage.enterpasswordfield("admin");
	  homepage=loginpage.signInButtonClick();
	  managenews=homepage.manageNewsSection();
	  managenews=managenews.addNewNews().enterNewNews().savingNews();
	  /*loginpage.signInButtonClick();
	  ManageNewsPage managenews=new ManageNewsPage(driver);
	  managenews.manageNewsSection();
	  managenews.addNewNews();
	  managenews.enterNewNews();
	  managenews.savingNews();*/
	  //boolean isalertdisplayed=managenews.isNewsaddedSuccessfully();
	  //Assert.assertEquals(isalertdisplayed, Constant.ALERTDISPLAYEDFORMANAGENEWS);  
  }
}

