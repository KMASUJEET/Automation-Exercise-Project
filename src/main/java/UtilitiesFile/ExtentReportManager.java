package UtilitiesFile;

import java.awt.Desktop;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Properties;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;


public class ExtentReportManager implements ITestListener {
	// UI of the report
	public ExtentSparkReporter SparkReporter;
	// Populate common information on the report
	public ExtentReports extent;
	// Creating test case entries and update
	public ExtentTest test;
	String repName;
	Properties P;

	@Override
	public void onStart(ITestContext testContext) {

		// Load properties file
		try {
			FileReader file = new FileReader(".//src//main//java//Config.Properties");
			P = new Properties();
			P.load(file);
		} catch (Exception e) {
			e.printStackTrace();
		}

		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		repName = "Test-Report-" + timeStamp + ".html";

		SparkReporter = new ExtentSparkReporter(".\\AutomationExercise-reports\\" + repName);

		SparkReporter.config().setDocumentTitle("Automation Report");
		SparkReporter.config().setReportName("Functional Testing");
		SparkReporter.config().setTheme(Theme.DARK);

		extent = new ExtentReports();
		extent.attachReporter(SparkReporter);

		// Setting System Information

		extent.setSystemInfo("Module", "Product Serch");
		extent.setSystemInfo("Sub Module", "Add to Cart");

		// Fetch OS and Browser from test context
		String os = testContext.getCurrentXmlTest().getParameter("os");
		extent.setSystemInfo("Operating System", os);

		String browser = testContext.getCurrentXmlTest().getParameter("browser");
		extent.setSystemInfo("Browser", browser);

		List<String> includedGroups = testContext.getCurrentXmlTest().getIncludedGroups();
		if (!includedGroups.isEmpty()) {
			extent.setSystemInfo("Groups", includedGroups.toString());
		}

		// Fetch execution_env and sdet_name from properties file
		extent.setSystemInfo("Execution Environment", P.getProperty("ExecutionEnvironment"));
		extent.setSystemInfo("SDET Name", P.getProperty("ExecutedBy"));
		extent.setSystemInfo("PROJECT", P.getProperty("ProjectName"));
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		test = extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.PASS, result.getName() + " got Successfully Executed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		test = extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.FAIL, result.getName() + " got failed ");
		test.log(Status.INFO, result.getThrowable().getMessage());
		try {
			String imgPath = new TestBase.CommonClass().CaptureScreen(result.getName());
			test.addScreenCaptureFromPath(imgPath);

		} catch (Exception el) {
			el.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		test = extent.createTest(result.getClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.SKIP, result.getName() + " got skipped ");
		test.log(Status.SKIP, result.getThrowable().getMessage());
	}

	@Override
	public void onFinish(ITestContext testcontext) {
		extent.flush();
		String pathOfExtentReport = System.getProperty("user.dir") + "\\AutomationExercise-reports\\" + repName;
		File extentReport = new File(pathOfExtentReport);
		try {
			Desktop.getDesktop().browse(extentReport.toURI());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}

