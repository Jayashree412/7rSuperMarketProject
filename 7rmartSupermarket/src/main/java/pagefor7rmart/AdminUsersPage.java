package pagefor7rmart;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import utilities.PageUtility;
import utilities.WaitUtility;

public class AdminUsersPage
{
	public WebDriver driver;
	PageUtility pageutil=new PageUtility();//pageutility object
	WaitUtility waitutil=new WaitUtility();//waitutil object

	public AdminUsersPage(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[text()=' New']") WebElement newButton;
	@FindBy(xpath="//input[@id='username']") WebElement userName;
	@FindBy(xpath="//input[@id='password']") WebElement passWord;
	@FindBy(xpath="//select[@id='user_type']") WebElement userType;
	@FindBy(xpath="//button[@name='Create']") WebElement saveButton;
	@FindBy(xpath="//div[@class='alert alert-success alert-dismissible']") WebElement alert;
	@FindBy(xpath="//a[@class='btn btn-rounded btn-primary']") WebElement adminSearch;
	@FindBy(xpath="//i[@class='fa fa-search']") WebElement searchButton;
	@FindBy(xpath="//select[@class='form-control']") WebElement searchUserType;
	
	public AdminUsersPage newUserAdding()
	{
		newButton.click();
		return this;
	}
	public AdminUsersPage username(String username)
	{
		userName.sendKeys(username);
		return this;
		
	}
	public AdminUsersPage password(String password)
	{
		passWord.sendKeys(password);
		return this;
	}
	/*public void typeSelection()
	{
		pageutil.selectByVisibleText(userType, "Partner");//using Pageutility to select value from dropdown
		//Select select=new Select(userType);
		//select.selectByVisibleText("Partner");
	}*/
	public AdminUsersPage typeSelectionOne()
	{
		pageutil.selectByIndex(userType, 3);
		return this;
		//waitutil.waitMethodThree(driver, userType);
	}
	public AdminUsersPage savinAdminDetails()
	{
		//waitutil.waitForElementToBeClicked(driver, saveButton);//adding wait util
		saveButton.click();
		return this;
	}
	/*public boolean isAlertDisplayedForExistingUser()
	{
		return alert.isDisplayed();
	}*/
	public AdminUsersPage searchAdmin()
	{
		adminSearch.click();
		return this;
		//waitutil.waitMethodTwo(driver, adminSearch);
	}
	/*public void adminSearchButtonClick()
	{
		adminSearch.click();
	}*/
	public AdminUsersPage searchtypeThree()
	{
		pageutil.searchSearchByValue(searchUserType, "staff");
		return this;
	}
	public AdminUsersPage searchAdminButton()
	{
		searchButton.click();
		return this;
	}
	
}
/*public void typeSelectionTwo()
{
	pageutil.selectByValue(userType, "db");
}*/

/*public void searchTypeOne()
{
	pageutil.searchSelectByVisibleText(searchUserType, "Admin");
}
public void searchTypeTwo()
{
	pageutil.searchSelectByIndex(searchUserType, 1);
}*/
