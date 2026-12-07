package utils;

import base.BaseTest;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.WebDriverException;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class ExtentListener implements ITestListener {
    private static final ExtentReports EXTENT = createExtentReports();
    private static final ThreadLocal<ExtentTest> CURRENT_TEST = new ThreadLocal<>();

    private static ExtentReports createExtentReports() {
        try {
            Path reportDirectory = Path.of("test-output");
            Files.createDirectories(reportDirectory);
            ExtentSparkReporter sparkReporter =
                    new ExtentSparkReporter(reportDirectory.resolve("ExtentReport.html").toString());
            sparkReporter.config().setDocumentTitle("DemoQA Automation Results");
            sparkReporter.config().setReportName("Selenium TestNG Execution");

            ExtentReports reports = new ExtentReports();
            reports.attachReporter(sparkReporter);
            reports.setSystemInfo("Framework", "Selenium 4 + TestNG");
            reports.setSystemInfo("Java", System.getProperty("java.version"));
            return reports;
        } catch (IOException e) {
            throw new IllegalStateException("Unable to create the Extent report output directory.", e);
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        if (result.getParameters().length > 0) {
            testName += " " + Arrays.deepToString(result.getParameters());
        }
        CURRENT_TEST.set(EXTENT.createTest(testName)
                .assignCategory(result.getTestClass().getName()));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        currentTest().pass("Test passed.");
        CURRENT_TEST.remove();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = currentTest();
        test.fail(result.getThrowable());
        try {
            String screenshot = BaseTest.captureScreenshotAsBase64();
            test.addScreenCaptureFromBase64String(screenshot, "Failure screenshot");
        } catch (WebDriverException | IllegalStateException e) {
            test.warning("Failure screenshot could not be captured: " + e.getMessage());
        }
        CURRENT_TEST.remove();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        if (result.getThrowable() == null) {
            currentTest().skip("Test skipped.");
        } else {
            currentTest().skip(result.getThrowable());
        }
        CURRENT_TEST.remove();
    }

    @Override
    public void onFinish(ITestContext context) {
        EXTENT.flush();
    }

    private ExtentTest currentTest() {
        ExtentTest test = CURRENT_TEST.get();
        if (test == null) {
            throw new IllegalStateException("No Extent test is associated with the current test thread.");
        }
        return test;
    }
}