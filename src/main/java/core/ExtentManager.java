package core;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.io.File;

public class ExtentManager {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> tl = new ThreadLocal<>();

    public static ExtentReports getExtent() {

        if (extent == null) {

            String reportPath =
                    System.getProperty("user.dir") + "/reports/AutomationReport.html";

            // 🔥 DELETE OLD REPORT EVERY RUN
            File reportFile = new File(reportPath);
            if (reportFile.exists()) {
                reportFile.delete();
            }

            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
            extent = new ExtentReports();
            extent.attachReporter(spark);
        }

        return extent;
    }

    public static ExtentTest createTest(String name) {
        ExtentTest test = getExtent().createTest(name);
        tl.set(test);
        return test;
    }

    public static ExtentTest getTest() {
        return tl.get();
    }

    public static void flush() {
        if (extent != null) {
            extent.flush();
            extent = null; // 🔥 IMPORTANT — allows fresh report next run
        }
    }
}
