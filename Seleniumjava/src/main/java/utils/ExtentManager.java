package utils;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {
        ExtentSparkReporter reporter =
            new ExtentSparkReporter("reports/ExtentReport.html");

        extent = new ExtentReports();
        extent.attachReporter(reporter);
        extent.setSystemInfo("Tester", "Yamini");
        extent.setSystemInfo("Environment", "QA");
        return extent;
    }

	
}