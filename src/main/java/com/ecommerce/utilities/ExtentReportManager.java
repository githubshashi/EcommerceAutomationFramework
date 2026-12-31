package com.ecommerce.utilities;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

    private static ExtentReports extentReports;
    private static final ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();
    
    public static synchronized void initReport() 
    {
       if (extentReports != null) 
        {
            return;
        }

        try {
            Path reportDirectory = Paths.get("reports");
            Files.createDirectories(reportDirectory);

            String reportPath = reportDirectory.resolve("ExtentReport.html").toAbsolutePath().toString();

            ExtentSparkReporter sparkReporter =new ExtentSparkReporter(reportPath);

            sparkReporter.config().setDocumentTitle("E-commerce Automation Report");
            sparkReporter.config().setReportName("Automation Execution Results");

            extentReports = new ExtentReports();
            extentReports.attachReporter(sparkReporter);
            extentReports.setSystemInfo("Project","Ecommerce Automation Framework");
            extentReports.setSystemInfo("Tester","QA Automation");
            extentReports.setSystemInfo("Environment","QA");

            System.out.println("Extent Report initialized: " + reportPath);

        } catch (IOException e) {
            throw new RuntimeException(
                    "Unable to initialize Extent Report", e);
        }
    }

    public static void createTest(String testName) {

        ExtentTest test = extentReports.createTest(testName);
        extentTest.set(test);
    }

    public static ExtentTest getTest() {
        return extentTest.get();
    }

    public static void flushReport() {

        if (extentReports != null) 
        {
            extentReports.flush();
            System.out.println("Extent Report generated successfully");
        }
        extentTest.remove();
    }
}