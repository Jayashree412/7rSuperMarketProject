package pagefor7rmart;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageNewsPage 
{
	public WebDriver driver;

	public ManageNewsPage(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath=" //a[text()=' New']") WebElement newNews;
	@FindBy(xpath="//textarea[@placeholder='Enter the news']") WebElement provideNews;
	@FindBy(xpath="//button[@type='submit']") WebElement saveButton;
	@FindBy(xpath="//div[@class='alert alert-success alert-dismissible']")WebElement alertForAddingNews;
	
	
	public ManageNewsPage addNewNews()
	{
		newNews.click();
		return this;
	}
	public ManageNewsPage enterNewNews()
	{
		provideNews.sendKeys("Hello Everyone,Jayashree Here!!");
		return this;
	}
	public ManageNewsPage savingNews()
	{
		saveButton.click();  
		return this;
	}
	/*public ManageNewsPage boolean isNewsaddedSuccessfully()
	{
		return alertForAddingNews.isDisplayed();
		return this;
	}*/
	}
