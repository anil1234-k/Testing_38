package ExtentReports1;

import org.testng.ITestContext;
import org.testng.ITestListener;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Reports1 implements ITestListener{

	public ExtentSparkReporter esr;
	
	public ExtentReports er;
	
	public ExtentTest et;
	
	public void onStart(ITestContext tr) {
		esr = new ExtentSparkReporter("");
		esr.config().setDocumentTitle(null);
		esr.config().setReportName(null);
		esr.config().setTheme(null);
		
		er = new ExtentReports();
		er.attachReporter(esr);
		er.setSystemInfo(null, null);
		er.setSystemInfo(null, null);
		er.setSystemInfo(null, null);
	}
	public void OnTestSuccess(ITestContext tt) {
		et = er.createTest(tt.getName());
		et.log(Status.PASS, MarkupHelper.createLabel(tt.getName(), ExtentColor.GREEN));
	}
	public void OnTestFailure(ITestContext tc) {
		et=er.createTest(tc.getName());
		et.log(Status.FAIL, MarkupHelper.createLabel(tc.getName(), ExtentColor.RED));
	}
	public void OnTestSkip(ITestContext td) {
		et=er.createTest(td.getName());
		et.log(Status.SKIP, MarkupHelper.createLabel(td.getName(), ExtentColor.GREY));
		
	}
	
	
}
