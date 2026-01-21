package ExtentReports1;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Reports implements ITestListener{

	public ExtentSparkReporter extent;
	
	public ExtentReports reports;
	
	public ExtentTest test;
	
	public void OnStart(ITestContext tr) {
		extent = new ExtentSparkReporter("C:\\Users\\pc\\eclipse-workspace\\Testing_38\\ExtentReport\\LumaReport3.html");
		extent.config().setDocumentTitle("LumaReports");
		extent.config().setReportName("Anil");
		extent.config().setTheme(Theme.DARK);
		
		reports = new ExtentReports();
		reports.attachReporter(extent);
		reports.setSystemInfo("Username", "Anil");
		reports.setSystemInfo("HostName", "LocalHost");
		reports.setSystemInfo("OS", "Windows10");
		reports.setSystemInfo("Browser", "Chrome");
		reports.setSystemInfo("Environment", "QA");
	}
	
	public void OnTestSuccess(ITestContext tr) {
		test = reports.createTest(tr.getName());
		test.log(Status.PASS, MarkupHelper.createLabel(tr.getName(), ExtentColor.GREEN));
	}
	public void OnTestFailure(ITestResult tr) {
		test = reports.createTest(tr.getName());
		test.log(Status.FAIL, MarkupHelper.createLabel(tr.getName(), ExtentColor.RED));
	}
	
	public void OnTestSkip(ITestResult tr) {
		test = reports.createTest(tr.getName());
		test.log(Status.SKIP, MarkupHelper.createLabel(tr.getName(), ExtentColor.GREY));
	}
	
	public void Onflush(ITestContext tg) {
		reports.flush();
	}
	
	
	
}
