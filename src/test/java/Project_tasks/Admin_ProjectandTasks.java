package Project_tasks;
import org.springframework.context.annotation.Description;
import org.springframework.web.util.WebUtils;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import Reports.EmailUtil;
import Reports.ExtentManager;
import io.restassured.response.Response;
import javax.mail.*;
import javax.mail.internet.*;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.util.UUID;

public class Admin_ProjectandTasks extends ExtentManager {
	private static UUID id;
	private static String token = ("3130b02651e6a5f10d47d49cd8954355fbf35eeb");
	protected static ExtentReports extent;
	protected static ExtentTest test;


	@BeforeClass
	public void setupReport() {
		extent = ExtentManager.getInstance();
		// Initialize HTML Reporter
		ExtentSparkReporter htmlReporter = new ExtentSparkReporter("target/extent-report.html");
		htmlReporter.config().setDocumentTitle("API Automation Report");
		htmlReporter.config().setReportName("Project & Tasks API Report");

		// Initialize ExtentReports
		extent = new ExtentReports();
		extent.attachReporter(htmlReporter);
	}
	@Test(priority=1)
	public void getCompanydetailsinDashboard()
	{
		test = extent.createTest("Verify Company details is displayed in the dashboard");

		test.info("-------------------| Get company details from Dashboard|----------------------");

		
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
		test = extent.createTest("Verify Designtion list is displayed in the Dashboard");

		test.info("-------------------| Get company details from Dashboard|----------------------");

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
	
		test = extent.createTest("Verify Project list is displayed in the Dashboard");

		test.info("-------------------| Get Project list in Dashboard|----------------------");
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
		test = extent.createTest("Verify Location list is displayed in the Dashboard");

		test.info("-------------------| Get Location list in Dashboard|----------------------");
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
		test = extent.createTest("Verify it is able to download report from Dashboard");

		test.info("-------------------| Post request download report from Dashboard|----------------------");
			try {
				String payload = "{\r\n"
	            		+ "   \"id\": \r\n"
	            		+ "\"4c482139-7aa3-45a6-88fc-f911eea8003a\"\r\n"
	            		+ "}}";
;
				System.out.println("📩 Request Payload:\n" + payload);
		        test.info("📩 Request Payload:<pre>" + payload + "</pre>");
		
	    Response response =
	        given()
	            .baseUri("https://uat-app.api.nymbleup.com/")
	            .header("Authorization", "Bearer " + token)
	            .contentType("application/json")
	            .body(payload)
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
		test = extent.createTest("Verify it is able to download compliant report from Dashboard");

		test.info("-------------------| Post request download compliant report from Dashboard|----------------------");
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
	@Test(priority=7)
	@Description("Get user self details from Project and Tasks API")

	public void getdesignationlistinPT() {
		test = extent.createTest("Verify users details API displays the user details in active tab");

		test.info("-------------------| Get user details from active tab|----------------------");

		try {
			Response response = 
					given()
					.baseUri("https://burgerking.api.nymbleup.com")
					.header("Authorization", "Bearer " + token)
					.when()
					.get("/api/v1/users/self/");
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

	@Test(priority=8)
	public void getLocationdetailsinPT()
	{
		test = extent.createTest("Verify Location API can list the locations in  Active tab");
		System.out.println("-------------------| Get location list in Active tab |----------------------");
		try {
			Response response = 
					given()
					.baseUri("https://burgerking.api.nymbleup.com")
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
	
	@Test(priority = 9)
	public void Postprojectlist() {
		test = extent.createTest("Verify the active tab shows the Project List in Active tab");
		System.out.println("-------------------| Get Project List from Active tab |----------------------");
		try {
			Response response = 
					given()
					.baseUri("https://burgerking.api.nymbleup.com")
					.header("Authorization", "Bearer " + token)
					.contentType("application/json")
					.body("{\r\n"
							+ "    \"location\": \"066ac8dc-9ec2-4a09-8ac0-610b4b7b5e23\",\r\n"
							+ "    \"date\": \"2025-08-28\",\r\n"
							+ "    \"execution_type\": \"project\"\r\n"
							+ "}")
					.when()
					.post("/api/v1/tasks/execution/projects/list/");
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


	@Test(priority=10)
	public void getAnytimeprojectlist()
	{


		test = extent.createTest("Verify AnyTime frequency Project are Listed in active tab");
		System.out.println("-------------------| Get AnyTime frequency Project List in Active tab |----------------------");
		try {
			Response response = 
					given()
					.baseUri("https://burgerking.api.nymbleup.com")
					.header("Authorization", "Bearer " + token)
					.when()
					.get("/api/v1/tasks/execution_setup/?frequency=anytime&fields=id,project_info&outlet_id=05114ae8-41e6-4563-ad81-c98a117b75ef&exclude_inactive=true");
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
	@Test(priority=11)
	public void getManagetablist()
	{
		test = extent.createTest("Verify project list is displayed in Manage tab");
		System.out.println("-------------------| Get project list in Manage tab  |----------------------");
		try {
			Response response = 


					given()
					.baseUri("https://burgerking.api.nymbleup.com")
					.header("Authorization", "Bearer " + token)
					.when()
					.get("api/v1/tasks/execution_setup/?project=&execution_type=project");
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
	@Test(priority=12)
	public void getManage_CreateProject_Categorylist()
	{

		test = extent.createTest("Verify Categories are listed in the Manage tab");
		System.out.println("-------------------| Get Manage tab project List  |----------------------");
		try {
			Response response = 


					given()
					.baseUri("https://burgerking.api.nymbleup.com")
					.header("Authorization", "Bearer " + token)
					.when()
					.get("/api/v1/tasks/form_category/?get_all=true");
			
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
	@Test(priority=13)
	public void getManage_CreateProject_OuletList()
	{
		test = extent.createTest("Verify that the outlets are displayed in the create project page in Manage tab");
		System.out.println("-------------------| Get Outlet list in create project form Manage tab|----------------------");
		try {
			Response response = 
					given()
					.baseUri("https://burgerking.api.nymbleup.com")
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
	@Test(priority=14)
	public void getManage_CreateProject_designationlist()
	{
		test = extent.createTest(" Verify that the designation are displayed in the create project page in Manage tab");
		System.out.println("-------------------| Post designation list in create project form Manage tab |----------------------");
		try {
			Response response = 
					given()
					.baseUri("https://burgerking.api.nymbleup.com")
					.header("Authorization", "Bearer " + token)
					.when()
					.post("api/v1/users/designations/list/?get_all=true");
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
	@Test(priority=15)
	public void getManage_CreateProject_Category_formlist()
	{
		test = extent.createTest(" Verify that the forms are displayed in the create project page in Manage tab");
		System.out.println("-------------------| Get Form list in create project form Manage tab  |----------------------");
		try {
			Response response = 
					given()
					.baseUri("https://burgerking.api.nymbleup.com")
					.header("Authorization", "Bearer " + token)
					.when()
					.get("/api/v1/tasks/form/?form_category_id=2f4f1601-8d04-4c43-afb8-76a4a12f1c7b");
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
	@Test(priority = 16)
	public void Postproject() {
		test = extent.createTest(" Verify whether it is able to create new project");
		System.out.println("-------------------|Post request create project |----------------------");
		try {
		String payload = "{\r\n"
				+ "    \"project\": {\r\n"
				+ "        \"name\": \"4. Project test\"\r\n"
				+ "    },\r\n"
				+ "    \"execution_setup\": {\r\n"
				+ "        \"auto_approve_days\": 7,\r\n"
				+ "        \"actions_to_be_completed_by\": [\r\n"
				+ "            \"915bee57-aeef-4d04-a236-06f5f16ab145\"\r\n"
				+ "        ],\r\n"
				+ "        \"actions_approval_by\": [\r\n"
				+ "            \"94053671-c98b-4e20-a9c8-107adffc4828\"\r\n"
				+ "        ],\r\n"
				+ "        \"actions_approval_required\": true,\r\n"
				+ "        \"project_sign_off_required\": false,\r\n"
				+ "        \"auditor_sign_required\": false,\r\n"
				+ "        \"auditee_designations\": [],\r\n"
				+ "        \"days_for_due_date\": 7,\r\n"
				+ "        \"auto_actions_applicable\": true,\r\n"
				+ "        \"manual_actions_applicable\": true,\r\n"
				+ "        \"actions_attachment_mandatory\": true,\r\n"
				+ "        \"on_actions_open\": \"hold_project\",\r\n"
				+ "        \"execution_type\": \"project\",\r\n"
				+ "        \"assign_to\": \"designation\",\r\n"
				+ "        \"assign_by\": \"location\",\r\n"
				+ "        \"designations\": [\r\n"
				+ "            \"915bee57-aeef-4d04-a236-06f5f16ab145\"\r\n"
				+ "        ],\r\n"
				+ "        \"locations\": [\r\n"
				+ "            \"066ac8dc-9ec2-4a09-8ac0-610b4b7b5e23\"\r\n"
				+ "        ],\r\n"
				+ "        \"validity_start_date\": \"2025-09-01\",\r\n"
				+ "        \"validity_end_date\": \"2025-09-02\",\r\n"
				+ "        \"validity_never_ends\": false,\r\n"
				+ "        \"frequency\": \"anytime\",\r\n"
				+ "        \"daily_schedule_plan\": \"anytime\",\r\n"
				+ "        \"weekly_schedule_plan\": \"anyday_in_the_week\",\r\n"
				+ "        \"monthly_schedule_plan\": \"anytime_of_the_month\",\r\n"
				+ "        \"months_list\": [\r\n"
				+ "            \"jan\"\r\n"
				+ "        ],\r\n"
				+ "        \"date_range_start\": 1,\r\n"
				+ "        \"date_range_end\": 1,\r\n"
				+ "        \"are_grades_applicable\": false,\r\n"
				+ "        \"notification_designations\": [\r\n"
				+ "            \"915bee57-aeef-4d04-a236-06f5f16ab145\"\r\n"
				+ "        ],\r\n"
				+ "        \"report_designations\": [\r\n"
				+ "            \"915bee57-aeef-4d04-a236-06f5f16ab145\"\r\n"
				+ "        ],\r\n"
				+ "        \"notification_on_project_start\": true,\r\n"
				+ "        \"notification_on_project_completed\": true,\r\n"
				+ "        \"notification_on_project_overdue\": true,\r\n"
				+ "        \"reminder_before_project_starts\": \"00:00:00\",\r\n"
				+ "        \"reminder_before_project_ends\": \"00:00:00\"\r\n"
				+ "    },\r\n"
				+ "    \"execution_category_mappings\": [\r\n"
				+ "        {\r\n"
				+ "            \"form_category\": \"2f4f1601-8d04-4c43-afb8-76a4a12f1c7b\",\r\n"
				+ "            \"forms\": [\r\n"
				+ "                \"aa2142d6-4cc9-4c07-9ccf-2cf9c1949ceb\"\r\n"
				+ "            ],\r\n"
				+ "            \"is_critical\": false,\r\n"
				+ "            \"allowed_on\": \"all\",\r\n"
				+ "            \"points\": 13\r\n"
				+ "        }\r\n"
				+ "    ],\r\n"
				+ "    \"daily_schedule_times\": [],\r\n"
				+ "    \"week_schedule_days\": [],\r\n"
				+ "    \"month_schedule_dates\": [],\r\n"
				+ "    \"grades\": []\r\n"
				+ "}"
;
		System.out.println("📩 Request Payload:\n" + payload);
        test.info("📩 Request Payload:<pre>" + payload + "</pre>");
			Response response = 


					given()
					.baseUri("https://burgerking.api.nymbleup.com")
					.header("Authorization", "Bearer " + token)
					.contentType("application/json")
					.body(payload)
					.when()
					.post("/api/v1/tasks/project/add/update/execution/");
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



	@Test(priority = 20)
	public void Postuserprojectcompletionfromadmin() {
		test = extent.createTest(" Verifu User is able to complete the Project from admin");
		System.out.println("-------------------| Post Project completion from admin |----------------------");
		try {
			String payload = "{\r\n"
					+ "        \"form_execution\": \"2f7de6a7-ad61-4454-9f5d-9b93d9e8ffe8\",\r\n"
					+ "        \"id\": \"557736b8-1fef-4f72-9d27-915e92f984ee\",\r\n"
					+ "        \"comment\": null,\r\n"
					+ "        \"marked_as_na\": false,\r\n"
					+ "        \"ticket_raised\": false,\r\n"
					+ "        \"boolean_input\": true,\r\n"
					+ "        \"text_input\": null,\r\n"
					+ "        \"number_input\": null,\r\n"
					+ "        \"repeat_number_input\": null,\r\n"
					+ "        \"number_input_3\": null,\r\n"
					+ "        \"input_option\": null,\r\n"
					+ "        \"multiple_input_options\": [],\r\n"
					+ "        \"form_question_execution_attachments\": [],\r\n"
					+ "        \"datetime_input\": null,\r\n"
					+ "        \"timer_input_data\": [],\r\n"
					+ "        \"date_input\": null,\r\n"
					+ "        \"time_input\": null\r\n"
					+ "    },\r\n"
					+ "    {\r\n"
					+ "        \"form_execution\": \"2f7de6a7-ad61-4454-9f5d-9b93d9e8ffe8\",\r\n"
					+ "        \"id\": \"ce8605ec-76df-4d08-8254-8bbd255e2161\",\r\n"
					+ "        \"comment\": null,\r\n"
					+ "        \"marked_as_na\": false,\r\n"
					+ "        \"ticket_raised\": false,\r\n"
					+ "        \"boolean_input\": false,\r\n"
					+ "        \"text_input\": null,\r\n"
					+ "        \"number_input\": null,\r\n"
					+ "        \"repeat_number_input\": null,\r\n"
					+ "        \"number_input_3\": null,\r\n"
					+ "        \"input_option\": null,\r\n"
					+ "        \"multiple_input_options\": [],\r\n"
					+ "        \"form_question_execution_attachments\": [],\r\n"
					+ "        \"datetime_input\": null,\r\n"
					+ "        \"timer_input_data\": [],\r\n"
					+ "        \"date_input\": null,\r\n"
					+ "        \"time_input\": null\r\n"
					+ "    },\r\n"
					+ "    {\r\n"
					+ "        \"form_execution\": \"2f7de6a7-ad61-4454-9f5d-9b93d9e8ffe8\",\r\n"
					+ "        \"id\": \"1199dc88-4759-49a7-8a06-e55d70143fa5\",\r\n"
					+ "        \"comment\": null,\r\n"
					+ "        \"marked_as_na\": false,\r\n"
					+ "        \"ticket_raised\": false,\r\n"
					+ "        \"boolean_input\": true,\r\n"
					+ "        \"text_input\": null,\r\n"
					+ "        \"number_input\": null,\r\n"
					+ "        \"repeat_number_input\": null,\r\n"
					+ "        \"number_input_3\": null,\r\n"
					+ "        \"input_option\": null,\r\n"
					+ "        \"multiple_input_options\": [],\r\n"
					+ "        \"form_question_execution_attachments\": [\r\n"
					+ "            {\r\n"
					+ "                \"file_path\": \"7a36db96-176c-4b36-82c3-25eeaa993e4bimages1.jpg\",\r\n"
					+ "                \"file_name\": \"images1.jpg\"\r\n"
					+ "            },\r\n"
					+ "            {\r\n"
					+ "                \"file_path\": \"0b6672e9-3487-4316-b4a9-be5a0cf3cdceimages2.jpg\",\r\n"
					+ "                \"file_name\": \"images2.jpg\"\r\n"
					+ "            },\r\n"
					+ "            {\r\n"
					+ "                \"file_path\": \"57946c5f-f24d-4383-be35-5d86527e85e0images3.jpg\",\r\n"
					+ "                \"file_name\": \"images3.jpg\"\r\n"
					+ "            },\r\n"
					+ "            {\r\n"
					+ "                \"file_path\": \"3c1f0450-c2ae-4360-adf0-c07ed9a48d4bimages4.jpg\",\r\n"
					+ "                \"file_name\": \"images4.jpg\"\r\n"
					+ "            }\r\n"
					+ "        ],\r\n"
					+ "        \"datetime_input\": null,\r\n"
					+ "        \"timer_input_data\": [],\r\n"
					+ "        \"date_input\": null,\r\n"
					+ "        \"time_input\": null\r\n"
					+ "    },\r\n"
					+ "    {\r\n"
					+ "        \"form_execution\": \"2f7de6a7-ad61-4454-9f5d-9b93d9e8ffe8\",\r\n"
					+ "        \"id\": \"561c12ec-8bbe-4f60-805d-146b7934525c\",\r\n"
					+ "        \"comment\": null,\r\n"
					+ "        \"marked_as_na\": false,\r\n"
					+ "        \"ticket_raised\": false,\r\n"
					+ "        \"boolean_input\": false,\r\n"
					+ "        \"text_input\": null,\r\n"
					+ "        \"number_input\": null,\r\n"
					+ "        \"repeat_number_input\": null,\r\n"
					+ "        \"number_input_3\": null,\r\n"
					+ "        \"input_option\": null,\r\n"
					+ "        \"multiple_input_options\": [],\r\n"
					+ "        \"form_question_execution_attachments\": [],\r\n"
					+ "        \"datetime_input\": null,\r\n"
					+ "        \"timer_input_data\": [],\r\n"
					+ "        \"date_input\": null,\r\n"
					+ "        \"time_input\": null\r\n"
					+ "    },\r\n"
					+ "    {\r\n"
					+ "        \"form_execution\": \"2f7de6a7-ad61-4454-9f5d-9b93d9e8ffe8\",\r\n"
					+ "        \"id\": \"062ed065-ce4d-43d5-a1e6-0084958c570f\",\r\n"
					+ "        \"comment\": null,\r\n"
					+ "        \"marked_as_na\": false,\r\n"
					+ "        \"ticket_raised\": false,\r\n"
					+ "        \"boolean_input\": true,\r\n"
					+ "        \"text_input\": null,\r\n"
					+ "        \"number_input\": null,\r\n"
					+ "        \"repeat_number_input\": null,\r\n"
					+ "        \"number_input_3\": null,\r\n"
					+ "        \"input_option\": null,\r\n"
					+ "        \"multiple_input_options\": [],\r\n"
					+ "        \"form_question_execution_attachments\": [\r\n"
					+ "            {\r\n"
					+ "                \"file_path\": \"4956e2c8-521a-48bd-9d42-dd8544e928bbimages1.jpg\",\r\n"
					+ "                \"file_name\": \"images1.jpg\"\r\n"
					+ "            }\r\n"
					+ "        ],\r\n"
					+ "        \"datetime_input\": null,\r\n"
					+ "        \"timer_input_data\": [],\r\n"
					+ "        \"date_input\": null,\r\n"
					+ "        \"time_input\": null\r\n"
					+ "    },\r\n"
					+ "    {\r\n"
					+ "        \"form_execution\": \"2f7de6a7-ad61-4454-9f5d-9b93d9e8ffe8\",\r\n"
					+ "        \"id\": \"873e2ac9-1ece-4ad2-9235-0859668a7aa3\",\r\n"
					+ "        \"comment\": null,\r\n"
					+ "        \"marked_as_na\": false,\r\n"
					+ "        \"ticket_raised\": false,\r\n"
					+ "        \"boolean_input\": true,\r\n"
					+ "        \"text_input\": null,\r\n"
					+ "        \"number_input\": null,\r\n"
					+ "        \"repeat_number_input\": null,\r\n"
					+ "        \"number_input_3\": null,\r\n"
					+ "        \"input_option\": null,\r\n"
					+ "        \"multiple_input_options\": [],\r\n"
					+ "        \"form_question_execution_attachments\": [\r\n"
					+ "            {\r\n"
					+ "                \"file_path\": \"6660f4c4-e077-4b9d-8a17-0e4573addf80images1.jpg\",\r\n"
					+ "                \"file_name\": \"images1.jpg\"\r\n"
					+ "            }\r\n"
					+ "        ],\r\n"
					+ "        \"datetime_input\": null,\r\n"
					+ "        \"timer_input_data\": [],\r\n"
					+ "        \"date_input\": null,\r\n"
					+ "        \"time_input\": null\r\n"
					+ "    },\r\n"
					+ "    {\r\n"
					+ "        \"form_execution\": \"2f7de6a7-ad61-4454-9f5d-9b93d9e8ffe8\",\r\n"
					+ "        \"id\": \"ae117233-5fd9-46a8-b2de-263714d7f0b5\",\r\n"
					+ "        \"comment\": null,\r\n"
					+ "        \"marked_as_na\": false,\r\n"
					+ "        \"ticket_raised\": false,\r\n"
					+ "        \"boolean_input\": true,\r\n"
					+ "        \"text_input\": null,\r\n"
					+ "        \"number_input\": null,\r\n"
					+ "        \"repeat_number_input\": null,\r\n"
					+ "        \"number_input_3\": null,\r\n"
					+ "        \"input_option\": null,\r\n"
					+ "        \"multiple_input_options\": [],\r\n"
					+ "        \"form_question_execution_attachments\": [],\r\n"
					+ "        \"datetime_input\": null,\r\n"
					+ "        \"timer_input_data\": [],\r\n"
					+ "        \"date_input\": null,\r\n"
					+ "        \"time_input\": null\r\n"
					+ "    }\r\n"
					;
			System.out.println("📩 Request Payload:\n" + payload);
	        test.info("📩 Request Payload:<pre>" + payload + "</pre>");
			Response response = 


					given()
					.baseUri("https://burgerking.api.nymbleup.com")
					.header("Authorization", "Bearer " + token)
					.contentType("application/json")
					.body(payload)
					.when()
					.post("api/v1/tasks/execution/form_questions/save/");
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
	 @Test(priority=21)
	 public void login() {
	 test = extent.createTest("Verify Login details is displayed in login ");

		test.info("-------------------| Post request User Login to details |----------------------");

		try {
			String payload = "{\r\n"
	                + "    \"email\": \"complete@nymbleup.com\",\r\n"
	                + "    \"password\": \"testpass\"\r\n"
	                + "}";
			System.out.println("📩 Request Payload:\n" + payload);
	        test.info("📩 Request Payload:<pre>" + payload + "</pre>");
	        
			Response response = 
					given()
					.baseUri("https://burgerking.api.nymbleup.com")
					.header("Authorization", "Bearer " + token)
					.contentType("application/json")
					.body(payload)
					.when()
					.post("/api/v1/users/login/");



			

	        int statusCode = response.getStatusCode();
	        String responseBody = response.getBody().asPrettyString();

	        // ✅ Log status code
	       // test.info("Status Code: " + statusCode);

	        if (statusCode == 200) {
	            test.pass("✅ API call successful. Status code: " + statusCode);
	        } else {
	            test.fail("❌ API call failed. Status code: " + statusCode);
	        }

	        // ✅ Log response in JSON format
	        test.pass("API Response:<pre>" + responseBody + "</pre>");

	    } catch (Exception e) {
	        test.fail("❌ Exception occurred: " + e.getMessage());
	    }
	}

	 
		
		 @Test(priority=22)
		 public void CompanyDetails() {
			 test = extent.createTest("Verify company details is displayed in login ");

				test.info("-------------------| Get request User company details |----------------------");

			try {
				Response response = 
						given()
						.baseUri("https://burgerking.api.nymbleup.com")
						.header("Authorization", "Bearer " + token)
						.when()
						.get("api/v1/company/self/");
				
						 int statusCode = response.getStatusCode();
		        String responseBody = response.getBody().asPrettyString();

		        // ✅ Log status code
		       // test.info("Status Code: " + statusCode);

		        if (statusCode == 200) {
		            test.pass("✅ API call successful. Status code: " + statusCode);
		        } else {
		            test.fail("❌ API call failed. Status code: " + statusCode);
		        }

		        // ✅ Log response in JSON format
		        test.pass("API Response:<pre>" + responseBody + "</pre>");

		    } catch (Exception e) {
		        test.fail("❌ Exception occurred: " + e.getMessage());
		    }
		
		 }
		 @Test(priority=23)
		 public void UserProjectlist() {
		 test = extent.createTest("Verify User project list is displayed in Active tab");

			test.info("-------------------| Post request User project list in Active tab |----------------------");
			try {
				String payload = "{\r\n"
						+ "    \"location\": \"066ac8dc-9ec2-4a09-8ac0-610b4b7b5e23\",\r\n"
						+ "    \"date\": \"2025-08-29\",\r\n"
						+ "    \"execution_type\": \"project\"\r\n"
						+ "}";
				System.out.println("📩 Request Payload:\n" + payload);
		        test.info("📩 Request Payload:<pre>" + payload + "</pre>");
			
				Response response = 
						given()
						.baseUri("https://burgerking.api.nymbleup.com")
						.header("Authorization", "Bearer " + token)
						.contentType("application/json")
						.body(payload)
						.when()
						.post("api/v1/tasks/execution/projects/list/");
						
						 int statusCode = response.getStatusCode();
		        String responseBody = response.getBody().asPrettyString();

		        // ✅ Log status code
		       // test.info("Status Code: " + statusCode);

		        if (statusCode == 200) {
		            test.pass("✅ API call successful. Status code: " + statusCode);
		        } else {
		            test.fail("❌ API call failed. Status code: " + statusCode);
		        }

		        // ✅ Log response in JSON format
		        test.pass("API Response:<pre>" + responseBody + "</pre>");

		    } catch (Exception e) {
		        test.fail("❌ Exception occurred: " + e.getMessage());
		    }
		}
		 @Test(priority=24)
		 public void UserProjectformlist() {
		 test = extent.createTest("Verify User Project form list in Active tab");

			test.info("-------------------| Post User form list in Active tab |----------------------");

			try {
				String payload ="{\r\n"
						+ "    \"location\": \"066ac8dc-9ec2-4a09-8ac0-610b4b7b5e23\",\r\n"
						+ "    \"date\": \"2025-08-29\",\r\n"
						+ "    \"project\": \"694fd824-578e-490e-a991-23471ccb75d2\",\r\n"
						+ "    \"project_execution\": \"b37c8530-6db4-48a8-855c-b79980ed5aa2\"\r\n"
						+ "}";
				System.out.println("📩 Request Payload:\n" + payload);
		        test.info("📩 Request Payload:<pre>" + payload + "</pre>");
				Response response = 
						given()
						.baseUri("https://burgerking.api.nymbleup.com")
						.header("Authorization", "Bearer " + token)
						.contentType("application/json")
						.body(payload)
						.when()
						.post("api/v1/tasks/execution/form_categories/list/");
						 int statusCode = response.getStatusCode();
		        String responseBody = response.getBody().asPrettyString();

		        // ✅ Log status code
		       // test.info("Status Code: " + statusCode);

		        if (statusCode == 200) {
		            test.pass("✅ API call successful. Status code: " + statusCode);
		        } else {
		            test.fail("❌ API call failed. Status code: " + statusCode);
		        }

		        // ✅ Log response in JSON format
		        test.pass("API Response:<pre>" + responseBody + "</pre>");

		    } catch (Exception e) {
		        test.fail("❌ Exception occurred: " + e.getMessage());
		    }
		}
		 @Test(priority=25)
		 public void UserProjectformquestionlist() {
		 test = extent.createTest("Verify User Project form Question list is displayed in Active tab");

			test.info("-------------------| Post request User Project form Question list in Active tab |----------------------");

			try {
				String payload ="{\r\n"
						+ "    \"location\": \"066ac8dc-9ec2-4a09-8ac0-610b4b7b5e23\",\r\n"
						+ "    \"form\": \"2199aeb8-240b-4040-a58a-c3782d365ee8\",\r\n"
						+ "    \"date\": \"2025-08-29\",\r\n"
						+ "    \"form_execution\": \"1876f42e-b0e8-4a79-9a78-ba705909b843\"\r\n"
						+ "}";
				System.out.println("📩 Request Payload:\n" + payload);
		        test.info("📩 Request Payload:<pre>" + payload + "</pre>");
				Response response = 
						given()
						.baseUri("https://burgerking.api.nymbleup.com")
						.header("Authorization", "Bearer " + token)
						.contentType("application/json")
						.body(payload)
						.when()
						.post("api/v1/tasks/execution/form_questions/list/");
						 int statusCode = response.getStatusCode();
		        String responseBody = response.getBody().asPrettyString();

		        // ✅ Log status code
		       // test.info("Status Code: " + statusCode);

		        if (statusCode == 200) {
		            test.pass("✅ API call successful. Status code: " + statusCode);
		        } else {
		            test.fail("❌ API call failed. Status code: " + statusCode);
		        }

		        // ✅ Log response in JSON format
		        test.pass("API Response:<pre>" + responseBody + "</pre>");

		    } catch (Exception e) {
		        test.fail("❌ Exception occurred: " + e.getMessage());
		    }
		}
		 @Test(priority=26)
		 public void Getusercurrentlocation() {
		 test = extent.createTest("Verify user current location is displayed ");

			test.info("-------------------| Get user current location |----------------------");

			try {
				Response response = 
						given()
						.baseUri("https://api.geoapify.com/")
						.header("Authorization", "Bearer " + token)
						.queryParam("apiKey", "2822bc2b5cf94eb5aab6e98a047ba9dc")
						.when()
						.get("v1/ipinfo?&");
						

				 int statusCode = response.getStatusCode();
			        String responseBody = response.getBody().asPrettyString();

			        // ✅ Log status code
			       // test.info("Status Code: " + statusCode);

			        if (statusCode == 200) {
			            test.pass("✅ API call successful. Status code: " + statusCode);
			        } else {
			            test.fail("❌ API call failed. Status code: " + statusCode);
			        }

			        // ✅ Log response in JSON format
			        test.pass("API Response:<pre>" + responseBody + "</pre>");

			    } catch (Exception e) {
			        test.fail("❌ Exception occurred: " + e.getMessage());
			    }
			}
		 @Test(priority = 27)
		 public void ImageUpload() {
		     test = extent.createTest("Verify it is able to upload images in the questions");
		     test.info("-------------------| Post request File Upload |----------------------");

		     File fileToUpload1 = new File("C:\\Users\\admin\\OneDrive\\Desktop\\Images\\images1.jpg");
		     File fileToUpload2 = new File("C:\\Users\\admin\\OneDrive\\Desktop\\Images\\images2.jpg");
		     File fileToUpload3 = new File("C:\\Users\\admin\\OneDrive\\Desktop\\Images\\images3.jpg");
		     File fileToUpload4 = new File("C:\\Users\\admin\\OneDrive\\Desktop\\Images\\images4.jpg");
		     try {
		         Response response =
		             given()
		                 .baseUri("https://burgerking.api.nymbleup.com")
		                 .header("Authorization", "Bearer " + token)
		                 .multiPart("attachments", fileToUpload1, "image/jpg") 
		                 .multiPart("attachments", fileToUpload2, "image/jpg")
		                 .multiPart("attachments", fileToUpload3, "image/jpg")
		                 .multiPart("attachments", fileToUpload4, "image/jpg")// file param
		                 .multiPart("storage", "task")                          // ✅ try correct option
		             .when()
		                 .post("/api/v1/common/upload-image/");
		                 int statusCode = response.getStatusCode();
			        String responseBody = response.getBody().asPrettyString();

			        // ✅ Log status code
			       // test.info("Status Code: " + statusCode);

			        if (statusCode == 200) {
			            test.pass("✅ API call successful. Status code: " + statusCode);
			        } else {
			            test.fail("❌ API call failed. Status code: " + statusCode);
			        }

			        // ✅ Log response in JSON format
			        test.pass("API Response:<pre>" + responseBody + "</pre>");

			    } catch (Exception e) {
			        test.fail("❌ Exception occurred: " + e.getMessage());
			    }
			}
		 @Test(priority = 28)
		 public void ActionImageUpload() {
		     test = extent.createTest("Verify it is able to upload images in the Actions");
		     test.info("-------------------|Post request Action Image Upload |----------------------");

		     File fileToUpload1 = new File("C:\\Users\\admin\\OneDrive\\Desktop\\Images\\images1.jpg");
		     File fileToUpload2 = new File("C:\\Users\\admin\\OneDrive\\Desktop\\Images\\images2.jpg");
		     File fileToUpload3 = new File("C:\\Users\\admin\\OneDrive\\Desktop\\Images\\images3.jpg");
		     File fileToUpload4 = new File("C:\\Users\\admin\\OneDrive\\Desktop\\Images\\images4.jpg");
		     try {
		         Response response =
		             given()
		                 .baseUri("https://burgerking.api.nymbleup.com")
		                 .header("Authorization", "Bearer " + token)
		                 .multiPart("attachments", fileToUpload1, "image/jpg") 
		                 .multiPart("attachments", fileToUpload2, "image/jpg")
		                 .multiPart("attachments", fileToUpload3, "image/jpg")
		                 .multiPart("attachments", fileToUpload4, "image/jpg")// file param
		                 .multiPart("storage", "task")                          // ✅ try correct option
		             .when()
		                 .post("/api/v1/tasks/question_attachment/upload/");
		                 int statusCode = response.getStatusCode();
			        String responseBody = response.getBody().asPrettyString();

			        // ✅ Log status code
			       // test.info("Status Code: " + statusCode);

			        if (statusCode == 200) {
			            test.pass("✅ API call successful. Status code: " + statusCode);
			        } else {
			            test.fail("❌ API call failed. Status code: " + statusCode);
			        }

			        // ✅ Log response in JSON format
			        test.pass("API Response:<pre>" + responseBody + "</pre>");

			    } catch (Exception e) {
			        test.fail("❌ Exception occurred: " + e.getMessage());
			    }
			}
		 @Test(priority = 29)
		 public void ActionCreation() {
		     test = extent.createTest("Verify whether it is able to create Action");
		     test.info("-------------------| Post request Action Creation |----------------------");

		     try {
					String payload ="{\n" +
			                 "  \"action\": {\n" +
			                 "    \"form_question_execution\": \"557736b8-1fef-4f72-9d27-915e92f984ee\",\n" +
			                 "    \"issue_description\": \"test\",\n" +
			                 "    \"resolved_description\": \"\",\n" +
			                 "    \"due_date\": \"2025-08-30\",\n" +
			                 "    \"status\": \"in_progress\"\n" +
			                 "  }\n" +
			                 "}";
					System.out.println("📩 Request Payload:\n" + payload);
			        test.info("📩 Request Payload:<pre>" + payload + "</pre>");
		         

		         Response response = given()
		                 .baseUri("https://burgerking.api.nymbleup.com")
		                 .header("Authorization", "Bearer " + token)
		                 .contentType("application/json")
		                 .body(payload)   // ✅ send JSON directly
		                 .when()
		                 .post("api/v1/tasks/actions/add/update/");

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

