package mainprojectfor7mart;

import org.testng.annotations.Test;

import constants.Constant;
import utilities.ScreenShotUtility;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;

public class BaseClass 
{
	public Properties properties;
	public FileInputStream fis;
	public WebDriver driver;
	
  
  @Parameters("browser")
  @BeforeMethod(alwaysRun = true)
  public void beforeMethod(String browser) throws Exception 
  {	
	  try 
	  	{
			properties = new Properties();//property file object is created
			fis = new FileInputStream(Constant.GETBASEURL);//file input stream-to get the path of the file
			properties.load(fis);//path is loaded

		} 
	  catch (FileNotFoundException exception) //in case if exception occurs due to file not found
	  	{
			exception.printStackTrace();//to print the exception with detailed explanation. Inside exception class we have printstackTrace method
		}
		if (browser.equalsIgnoreCase("chrome")) 
		{
			driver = new ChromeDriver();
		} 
		else if (browser.equalsIgnoreCase("edge")) 
		{
			driver = new EdgeDriver();
		} 
		else if (browser.equalsIgnoreCase("firefox")) 
		{
			driver = new FirefoxDriver();
		} 
		else 
		{
			throw new Exception("invalid browser");
		}
	  //driver=new ChromeDriver();
	  driver.get(properties.getProperty("URL"));//in getproperty we pass the URL from the config file
	  driver.manage().window().maximize();
  }
  @AfterMethod(alwaysRun = true)
  
  public void afterMethod(ITestResult itResult) throws IOException 
  {
	  if (itResult.getStatus() == ITestResult.FAILURE)
	  {
		  ScreenShotUtility sc = new ScreenShotUtility();
			sc.captureFailureScreenShot(driver, itResult.getName());
		}
		if (driver != null) 
		{
			driver.quit();
		}	  
  }
}
//alwaysrun true--for browsers launch and closing, we use this method.Each @test needs to run 