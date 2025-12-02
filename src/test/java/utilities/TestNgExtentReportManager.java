package utilities;
 
import com.aventstack.extentreports.ExtentReports;

import com.aventstack.extentreports.ExtentTest;

import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import testBase.BaseClass;

import org.openqa.selenium.OutputType;

import org.openqa.selenium.TakesScreenshot;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.io.FileHandler;
 
import org.testng.ITestContext;

import org.testng.ITestListener;

import org.testng.ITestResult;

import java.awt.Desktop;
import java.io.File;

import java.io.IOException;

import java.text.SimpleDateFormat;

import java.util.Date;
 
/**

* Combined Extent Report Manager, Screenshot Utility and TestNG Listener

*/

public class TestNgExtentReportManager implements ITestListener {
	
  // 1) Extent Report Manager

    private static ExtentReports extent;

    private static ExtentTest test;

    private static ThreadLocal<ExtentTest> testLog = new ThreadLocal<>();
 
    private static String reportFolderPath;

    private static String reportFilePath;
 
    public static ExtentReports getReporter() {
 
        if (extent == null) {

            String timeStamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());

            reportFolderPath = System.getProperty("user.dir") + "/reports/Run_" + timeStamp + "/";

            reportFilePath = reportFolderPath + "ExtentReport.html";
 
            new File(reportFolderPath).mkdirs();

            new File(reportFolderPath + "screenshots/").mkdirs();
 
            ExtentSparkReporter spark = new ExtentSparkReporter(reportFilePath);

            spark.config().setReportName("Automation Test Execution Report");

            spark.config().setDocumentTitle("Test Execution Summary");
 
            extent = new ExtentReports();

            extent.attachReporter(spark);
 
            extent.setSystemInfo("Executed By", System.getProperty("user.name"));

            extent.setSystemInfo("OS", System.getProperty("os.name"));

            extent.setSystemInfo("Java Version", System.getProperty("java.version"));

        }

        return extent;

    }
 
    public static String getReportFolderPath() {

        return reportFolderPath;

    }
 
    public static String getScreenshotFolderPath() {

        return reportFolderPath + "screenshots/";

    }
    // 2) Screenshot Utility (Built-in)

    public static String takeScreenshot(WebDriver driver, String testName) {

        String timeStamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());

        String path = getScreenshotFolderPath() + testName + "_" + timeStamp + ".png";
 
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        File dest = new File(path);
 
        try {

            FileHandler.copy(src, dest);

        } catch (IOException e) {

            e.printStackTrace();

        }
 
        return path;

    }

    // 3) TestNG Listener (Built-in)
 
    @Override
    public void onTestStart(ITestResult result) {

        test = getReporter().createTest(result.getMethod().getMethodName());

        // ⭐ Show TestNG groups (Sanity / Regression / Master) in Extent Report
        test.assignCategory(result.getMethod().getGroups());

        testLog.set(test);
    }

 
    @Override

    public void onTestSuccess(ITestResult result) {

        testLog.get().pass("Test Passed Successfully");

    }
 
    @Override
    public void onTestFailure(ITestResult result) {

        testLog.get().fail(result.getThrowable());

        // ⭐ Get driver from BaseClass setup()
        WebDriver driver = (WebDriver) result.getTestContext().getAttribute("driver");

        if (driver != null) {
            // take screenshot
            String screenshotPath = takeScreenshot(driver, result.getMethod().getMethodName());

            // attach to Extent report
            testLog.get().addScreenCaptureFromPath(screenshotPath);
        }
    }


 
    @Override
    public void onFinish(ITestContext context) {

        getReporter().flush();

        try {
            String reportPath = getReportFolderPath() + "ExtentReport.html";
            File extentReport = new File(reportPath);

            if (extentReport.exists()) {
                Desktop.getDesktop().browse(extentReport.toURI());
                System.out.println("📄 Extent Report opened automatically.");
            } else {
                System.out.println("❗ Report file not found at: " + reportPath);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}

 