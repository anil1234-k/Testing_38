package extentReport1;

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

	public ExtentSparkReporter extent;
	
	public ExtentReports report;
	
	public ExtentTest test;
	
	public void OnStart(ITestContext tr) {
		extent = new ExtentSparkReporter("C:\\Users\\pc\\eclipse-workspace\\Testing_38\\ExtentReports1\\LumaReports1.html");
		extent.config().setDocumentTitle("Luma_Report");
		extent.config().setReportName("Luma_Login_Logout_ReLogin");
		extent.config().setTheme(Theme.DARK);
		
		report = new ExtentReports();
		report.attachReporter(extent);
		report.setSystemInfo("Username", "Anil");
		report.setSystemInfo("HostName", "LocalHost");
		report.setSystemInfo("OS", "Windows10");
		report.setSystemInfo("Browser", "Chrome");
		report.setSystemInfo("Environment", "QA");
		
	}
	
	public void OnTestSuccess(ITestResult tr) {
		test = report.createTest(tr.getName());
		test.log(Status.PASS, MarkupHelper.createLabel(tr.getName(), ExtentColor.GREEN));
	}
	
	public void OnTestFailure(ITestResult tr) {
		test = report.createTest(tr.getName());
		test.log(Status.FAIL, MarkupHelper.createLabel(tr.getName(), ExtentColor.RED));
	}
	
	public void OnTestSkip(ITestResult tr) {
		test = report.createTest(tr.getName());
		test.log(Status.SKIP, MarkupHelper.createLabel(tr.getName(), ExtentColor.GREY));
	}
	
	public void Onflush(ITestContext tg) {
		report.flush();
	}
	
	
	
}
