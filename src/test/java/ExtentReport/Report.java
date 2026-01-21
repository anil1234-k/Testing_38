package ExtentReport;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Report implements ITestListener{

	public ExtentSparkReporter report;
	//It provides the basic information of the document (report name,document Title,Theme of the report)
	public ExtentReports extent;
	//It provides the basic info of the User(Username,Hostname,OS,browser,Environment);
	
	public ExtentTest test;
	//It provides the basic info about the TestCases--> Pass/fail/skipped
	
	//preDefined methods(onstart,ontestSuccess,onTestfailure,ontestSkipped,onfinish)
	
	public void onStart(ITestContext tr) {
		//provided the info about the document
		report = new ExtentSparkReporter("C:\\Users\\pc\\eclipse-workspace\\Testing_38\\ExtentReport\\LumaReport2.html");
		report.config().setDocumentTitle("Luma_Report");
		report.config().setReportName("Luma Login-Logout-Relogin validations test");
		report.config().setTheme(Theme.DARK);
		
		extent = new ExtentReports();
		extent.attachReporter(report);
		extent.setSystemInfo("Username", "Anwesh");
		extent.setSystemInfo("HostName", "Local Host");
		extent.setSystemInfo("OS", "Windows10");
		extent.setSystemInfo("Browser", "Chrome");
		extent.setSystemInfo("Environment", "QA");
	}
	
	public void onTestSuccess(ITestResult tr) {
		test = extent.createTest(tr.getName());
		test.log(Status.PASS, MarkupHelper.createLabel(tr.getName(), ExtentColor.GREEN));
	}
	public void onTestFailure(ITestResult tr) {
		test = extent.createTest(tr.getName());
		test.log(Status.FAIL, MarkupHelper.createLabel(tr.getName(), ExtentColor.RED));
	}
	
	public void onTestSkipped(ITestResult tr) {
		test = extent.createTest(tr.getName());
		test.log(Status.SKIP, MarkupHelper.createLabel(tr.getName(), ExtentColor.ORANGE));
	}
	
	public void onFinish(ITestContext context) {
		extent.flush(); 	// it removes the Unnessary data to remove
	}
}
