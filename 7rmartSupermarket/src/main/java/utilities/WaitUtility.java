package utilities;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtility {
	public void waitForElementToBeClicked(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2000));
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}

	public void waitMethodTwo(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(1000));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//i[@class='fa fa-search']")));
	}

	public void waitMethodThree(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2000));
		wait.until(ExpectedConditions.elementToBeSelected(element));
	}

	public void waitMethodFour(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2000));
		wait.until(ExpectedConditions.titleContains(driver.getTitle()));
	}

	public void waitMethodFive(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2000));
		wait.until(ExpectedConditions.titleContains("Admin Users"));
	}

	public void waitAfterLogin(WebDriver driver, WebElement element) {
		WebDriverWait waitafterlogin = new WebDriverWait(driver, Duration.ofSeconds(200));
		waitafterlogin.until(ExpectedConditions.elementToBeClickable(element));
	}

	public void waitToAddImageInCategory(WebDriver driver, WebElement element) {
		WebDriverWait waitforimage = new WebDriverWait(driver, Duration.ofSeconds(500));
		waitforimage.until(ExpectedConditions.elementToBeSelected(element));
	}

	public void waitToSaveCategory(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(500));
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}
}

//adding wait for click or button
//Globally declare in class where we need to use wait and add this object