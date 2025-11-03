package pagefor7rmart;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage 
{
	public WebDriver driver;

	public HomePage(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	/*public void homepagealert()
	{
		driver.switchTo().alert();
		driver.switchTo().alert().accept();
	}*/
	@FindBy(xpath="(//a[@class='nav-link'])[2]") WebElement account;
	@FindBy(xpath="(//a[@class='dropdown-item'])[2]") WebElement logout;
	@FindBy(xpath="(//a[@class='small-box-footer'])[1]") WebElement adminMoreInfo;//adding this webWelement for more info here since the execution starts from here
	@FindBy(xpath="(//a[text()='More info '])[7]") WebElement managenews;
	
	public HomePage accountclick()
	{
		account.click();
		return this;
	}
	public HomePage logoutclick()//since this logout doesn't carry out action in login page we return the same.For reusability we use homepage itself
	{
		logout.click();
		return this;
	}
	public AdminUsersPage adminUsers()
	{
		adminMoreInfo.click();
		return new AdminUsersPage(driver);	
	}
	public ManageNewsPage manageNewsSection()
	{
		managenews.click();
		return new ManageNewsPage(driver);
	}
	
}
