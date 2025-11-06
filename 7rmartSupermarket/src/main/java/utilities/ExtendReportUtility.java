package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtendReportUtility {
	public static final ExtentReports extentReports = new ExtentReports();

	public synchronized static ExtentReports createExtentReports() {
		ExtentSparkReporter reporter = new ExtentSparkReporter("./extent-reports/extent-report.html");// where the
																										// folder should
																										// be stored
		reporter.config().setReportName("SevenRMartSuperMarket");// projectname
		extentReports.attachReporter(reporter);
		extentReports.setSystemInfo("organization", "Obsqura");
		extentReports.setSystemInfo("Name", "Jayashree");
		return extentReports;

	}
}
//Detailed Report generation
//For customized reports
//Aventstack dependency for extend report
//extentReports-constant variable
//this class is only for organization details
