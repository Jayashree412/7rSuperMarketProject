package pagefor7rmart;

import java.awt.AWTException;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import constants.Constant;
import utilities.FileUploadUtility;
import utilities.WaitUtility;

public class AddCategoryPage {
	public WebDriver driver;
	FileUploadUtility fileutil = new FileUploadUtility();
	WaitUtility waitutil = new WaitUtility();

	public AddCategoryPage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "(//a[text()='More info '])[9]")
	WebElement manageCategoryButton;
	@FindBy(xpath = "//a[text()=' New']")
	WebElement newButton;
	@FindBy(xpath = "//input[@placeholder='Enter the Category']")
	WebElement enterCategorySection;
	@FindBy(xpath = "(//span[text()='discount'])[1]")
	WebElement selectGroupsection;
	@FindBy(xpath = "//input[@id='main_img']")
	WebElement chooseFileButton;
	@FindBy(xpath = "//button[text()='Save']")
	WebElement saveButton;
	@FindBy(xpath = "//div[@class='alert alert-success alert-dismissible']")
	WebElement alertForCategory;

	public void manageCategorySelection() {
		manageCategoryButton.click();
	}

	public void newCategoryAdditionSection() {
		newButton.click();
	}

	public void addingCategorySection() {
		enterCategorySection.sendKeys("KFC image");
	}

	public void selectGroupSection() {
		selectGroupsection.click();
	}

	/*
	 * public void addingImageSection() { chooseFileButton.click();
	 * 
	 * }
	 */
	public void selectImageFile() throws AWTException// this sendkeys did not work
	{
		// waitutil.waitToAddImageInCategory(driver, chooseFileButton);
		fileutil.sendKeyforFileUpload(chooseFileButton, Constant.ATTACHMENTPATH);
		JavascriptExecutor executor = (JavascriptExecutor) driver;
		executor.executeScript("window.scrollBy(0,1000)");
		fileutil.robotClass(chooseFileButton, Constant.ATTACHMENTPATH);
	}

	/*
	 * public void selectImageUsingRobot(String path) throws AWTException {
	 * waitutil.waitToAddImageInCategory(driver, chooseFileButton);
	 * 
	 * }
	 */
	// add a method for Javascriptexecutor to scroll and click save button
	public void savingNewCategory() {
		// waitutil.waitToSaveCategory(driver, saveButton);
		saveButton.click();
	}

	public boolean verifyIfAddCategoryAlertIsDisplayed() {
		return alertForCategory.isDisplayed();
	}
}
