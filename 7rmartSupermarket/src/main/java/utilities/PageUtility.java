package utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class PageUtility {

	public void selectByVisibleText(WebElement element, String stringText)// Webelement created for the dropdown, the
																			// value to be selected from the dropdown
	{
		Select selectobj = new Select(element);
		selectobj.selectByVisibleText(stringText);
	}

	public void selectByIndex(WebElement element, int stringIndex) {
		Select selectobjone = new Select(element);
		selectobjone.selectByIndex(stringIndex);
	}

	public void selectByValue(WebElement element, String stringValue) {
		Select selectobjtwo = new Select(element);
		selectobjtwo.selectByValue(stringValue);
	}

	public void searchSelectByVisibleText(WebElement element, String stringText) {
		Select selectobjthree = new Select(element);
		selectobjthree.selectByVisibleText(stringText);
	}

	public void searchSelectByIndex(WebElement element, int stringIndex) {
		Select selectobjfour = new Select(element);
		selectobjfour.selectByIndex(stringIndex);
	}

	public void searchSearchByValue(WebElement element, String stringValue) {
		Select selectobjfive = new Select(element);
		selectobjfive.selectByValue(stringValue);
	}
}

//to help the pages-reusing codes can be provided here
//select class--can be provided here
//select by index,select by value,drag and drop,javascript executor,wait util 5 methods
