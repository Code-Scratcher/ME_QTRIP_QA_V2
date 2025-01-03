package qtriptest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ReportSingleton {
    
    private static ExtentReports extent = null;

    private ReportSingleton() {
        // making constructor private
    }

    public static ExtentReports getExtentReport() {
        if(extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter(System.getProperty("user.dir")+"ExtentReport.html");
            ExtentReports extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.createTest("TestName").pass("Test Passed");
        }
        return extent;
    }
}