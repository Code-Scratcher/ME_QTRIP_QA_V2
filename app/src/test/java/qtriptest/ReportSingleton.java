package qtriptest;

import java.io.IOException;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ReportSingleton {
    
    private static ExtentReports report = null;
    static ExtentTest test;

    private ReportSingleton() {
        // making constructor private
    }

    public static ExtentReports getExtentReport() throws IOException {
        if(report == null) {
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir")
            +"/test_output/ExtentReport/"
            +"QkartSanityTest"
            +".html");

            sparkReporter.loadXMLConfig(System.getProperty("user.dir")+"/extent_customization_configs.xml");

            report = new ExtentReports();
            report.attachReporter(sparkReporter);
            report.createTest("TestName").pass("Test Passed");
            // report.createTest("TestName").pass("Test Passed");
        }
        return report;
    }
}