package Project_tasks;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import Reports.EmailUtil;
import Reports.ExtentManager;
import io.restassured.response.Response;
import jdk.internal.net.http.common.Log;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.UUID;

public class BK_Project_Dashboard extends ExtentManager {
	
	private static UUID id;
	private static String token = ("3130b02651e6a5f10d47d49cd8954355fbf35eeb");
	protected static ExtentReports extent;
	protected static ExtentTest test;
	public static String reportPath = System.getProperty("user.dir") + "/target/extent-report.html";

	@BeforeClass
	public void setupReport() {
		extent = ExtentManager.getInstance();
		// Initialize HTML Reporter
		ExtentSparkReporter htmlReporter = new ExtentSparkReporter("target/extent-report.html");
		htmlReporter.config().setDocumentTitle("API Automation Report");
		htmlReporter.config().setReportName("Project & Tasks Dashboard API Report");

		// Initialize ExtentReports
		extent = new ExtentReports();
		extent.attachReporter(htmlReporter);
	}
	@Test(priority=1)
	public void getCompanydetailsinDashboard()
	{
		System.out.println("-------------------| Display Company details in Dashboard |----------------------");
		
		try {
		Response response=
		given()
		.baseUri("https://burgerking.api.nymbleup.com")
		.header("Authorization", "Bearer " + token)
		.when()
		.get("/api/v1/company/self/");
	
		int statusCode = response.getStatusCode();
        String responseBody = response.getBody().asPrettyString();

        if (statusCode == 200) {
            test.pass("✅ API call successful. Status code: " + statusCode);
        } else {
            test.fail("❌ API call failed. Status code: " + statusCode);
        }

        test.pass("API Response:<pre>" + responseBody + "</pre>");

    } catch (Exception e) {
        test.fail("❌ Exception occurred: " + e.getMessage());
    }
}

	@Test(priority=2)
	public void getdesignationdetailsinDashboard()
	{
		System.out.println("-------------------| Display designation details in Dashboard |----------------------");
		try {
			Response response=
		given()
		.baseUri("https://burgerking.api.nymbleup.com")
		.header("Authorization", "Bearer " + token)
		.when()
		.get("api/v1/tasks/execution/designations/list/");
			int statusCode = response.getStatusCode();
	        String responseBody = response.getBody().asPrettyString();

	        if (statusCode == 200) {
	            test.pass("✅ API call successful. Status code: " + statusCode);
	        } else {
	            test.fail("❌ API call failed. Status code: " + statusCode);
	        }

	        test.pass("API Response:<pre>" + responseBody + "</pre>");

	    } catch (Exception e) {
	        test.fail("❌ Exception occurred: " + e.getMessage());
	    }
	}
		
	@Test(priority=3)
	public void getprojectlistinDashboard()
	{
	
		System.out.println("-------------------| Display Project list in Dashboard |----------------------");
	try {
		Response response=
	
		given()
		.baseUri("https://burgerking.api.nymbleup.com")
		.header("Authorization", "Bearer " + token)
		.when()
		.get("api/v1/tasks/execution/dashboard/projects/list/");
		int statusCode = response.getStatusCode();
        String responseBody = response.getBody().asPrettyString();

        if (statusCode == 200) {
            test.pass("✅ API call successful. Status code: " + statusCode);
        } else {
            test.fail("❌ API call failed. Status code: " + statusCode);
        }

        test.pass("API Response:<pre>" + responseBody + "</pre>");

    } catch (Exception e) {
        test.fail("❌ Exception occurred: " + e.getMessage());
    }
}
	@Test(priority=4)
	public void getLocationdetailsinDashboard()
	{
		System.out.println("-------------------| Display Project list in Dashboard |----------------------");
		try {
			Response response=
		
		given()
		.baseUri("https://burgerking.api.nymbleup.com/")
		.header("Authorization", "Bearer " + token)
		.when()
		.get("api/v1/outlet/?get_all=true&type=store");
		int statusCode = response.getStatusCode();
	        String responseBody = response.getBody().asPrettyString();

	        if (statusCode == 200) {
	            test.pass("✅ API call successful. Status code: " + statusCode);
	        } else {
	            test.fail("❌ API call failed. Status code: " + statusCode);
	        }

	        test.pass("API Response:<pre>" + responseBody + "</pre>");

	    } catch (Exception e) {
	        test.fail("❌ Exception occurred: " + e.getMessage());
	    }
	}
	@Test(priority = 5)
	public void DownloadReport() {
		System.out.println("-------------------| Download Report |----------------------");
		try {
		
		
	    Response response =
	        given()
	            .baseUri("https://uat-app.api.nymbleup.com/")
	            .header("Authorization", "Bearer " + token)
	            .contentType("application/json")
	            .body("{\r\n"
	            		+ "   \"id\": \r\n"
	            		+ "\"9c3482e6-0e90-4163-a9f8-6cba2361f4c1\"\r\n"
	            		+ "}}")
	        .when()
	            .post("api/v1/tasks/execution/get_project_execution_data/");
	        int statusCode = response.getStatusCode();
        String responseBody = response.getBody().asPrettyString();

        if (statusCode == 200) {
            test.pass("✅ API call successful. Status code: " + statusCode);
        } else {
            test.fail("❌ API call failed. Status code: " + statusCode);
        }

        test.pass("API Response:<pre>" + responseBody + "</pre>");

    } catch (Exception e) {
        test.fail("❌ Exception occurred: " + e.getMessage());
    }
}
	@Test(priority=6)
	public void getDownloadCompliantReport()
	{
		System.out.println("-------------------|  Download compliant Report |----------------------");
		try {
			
			
		    Response response =
		given()
		.baseUri("https://burgerking.api.nymbleup.com/")
		.header("Authorization", "Bearer " + token)
		.when()
		.get("api/v1/outlet/?get_all=true&type=store");
		int statusCode = response.getStatusCode();
        String responseBody = response.getBody().asPrettyString();

        if (statusCode == 200) {
            test.pass("✅ API call successful. Status code: " + statusCode);
        } else {
            test.fail("❌ API call failed. Status code: " + statusCode);
        }

        test.pass("API Response:<pre>" + responseBody + "</pre>");

    } catch (Exception e) {
        test.fail("❌ Exception occurred: " + e.getMessage());
    }
}
	@AfterClass
	public void tearDown() {


	        if (extent != null) {
	            extent.flush();
	        }

		EmailUtil.sendEmailWithReport(
                "sagasharmi.avk@gmail.com",
                "API Automation Report",
                "Please find attached the latest API report.",
                ExtentManager.getReportPath()
        );
}}
	

