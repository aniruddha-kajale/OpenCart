package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import testBase.TestBase;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class ExtendReportManager implements ITestListener {
    public ExtentSparkReporter sparkReporter;
    public ExtentReports extent;
    public ExtentTest test;


    public void onStart(ITestContext context) {

        SimpleDateFormat df = new SimpleDateFormat("yyyyMMddHHmmss");
        String dt = df.format(new Date());

        String reportName = "myReport_"+dt;
        sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir") + "\\reports\\"+reportName+".html");

        sparkReporter.config().setDocumentTitle("Automation Report");
        sparkReporter.config().setReportName("QA Automation Report");
        sparkReporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        extent.setSystemInfo("QA Name", System.getProperty("user.name"));
        extent.setSystemInfo("Enironment name", " OpenCart Test Env");
        String os = context.getCurrentXmlTest().getParameter("os");
        extent.setSystemInfo("OS", os);
        String browsers = context.getCurrentXmlTest().getParameter("browser");
        extent.setSystemInfo("Browser", browsers);

        List<String> includedGroups = context.getCurrentXmlTest().getIncludedGroups();

        if (!includedGroups.isEmpty()) {
            extent.setSystemInfo("Groups", includedGroups.toString());
        }

    }

    public void onTestSuccess(ITestResult result) {
        test = extent.createTest(result.getTestClass().getName());
        test.assignCategory(result.getMethod().getGroups());
        test.log(Status.PASS, result.getName() + "test has been passed");
    }

    public void onTestFailure(ITestResult result) {
        test = extent.createTest(result.getTestClass().getName());
        test.assignCategory(result.getMethod().getGroups());
        test.log(Status.FAIL, result.getName() + " test has been failed");
        test.log(Status.INFO, result.getThrowable().getMessage());

        String impPath = new TestBase().captureScreen(result.getName());
        test.addScreenCaptureFromPath(impPath);

    }

    public void onTestSkipped(ITestResult result) {
        test = extent.createTest(result.getTestClass().getName());
        test.assignCategory(result.getMethod().getGroups());
        test.log(Status.SKIP, result.getName() + " test has been SKIPPED");
        test.log(Status.INFO, result.getThrowable().getMessage());
    }

    public void onFinish(ITestContext context) {
        extent.flush();
    }

}
