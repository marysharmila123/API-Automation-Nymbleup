package Reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
    private static ExtentReports extent;
    private static final String REPORT_PATH = System.getProperty("user.dir") + "/target/extent-report.html";

    // Singleton pattern to get ExtentReports instance
    public static ExtentReports getInstance() {
        if (extent == null) {
            // Create Spark reporter
            ExtentSparkReporter htmlReporter = new ExtentSparkReporter(REPORT_PATH);
            
            // Optional: customize report
            htmlReporter.config().setDocumentTitle("API Automation Report");
            htmlReporter.config().setReportName("RestAssured API Tests");

            // Create ExtentReports and attach reporter
            extent = new ExtentReports();
            extent.attachReporter(htmlReporter);

            // Optional: set system info
            extent.setSystemInfo("Tester", "Mary Sharmila");
            extent.setSystemInfo("Environment", "UAT");
        }
        return extent;
    }

    // Get the path of the report
    public static String getReportPath() {
        return REPORT_PATH;
    }
}
