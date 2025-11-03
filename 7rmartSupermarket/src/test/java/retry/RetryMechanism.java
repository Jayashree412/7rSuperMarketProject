package retry;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryMechanism implements IRetryAnalyzer//it is an interface
{
	int counter = 0;//initial value
	int retryLimit = 2;//retryLimit--abstract method in this interface

	public boolean retry(ITestResult result) //ITestResult--it is an interface inside this
	{

		if (counter < retryLimit)
		{
			counter++;
			return true;
	}
		return false;
	}
}

//check only if there are failure cases.