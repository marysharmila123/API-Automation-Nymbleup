package Project_tasks;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.util.UUID;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import Reports.EmailUtil;
import Reports.ExtentManager;
import io.restassured.response.Response;

public class User_ProjectandTask extends ExtentManager{

	private static UUID id;
	private static String token = ("3130b02651e6a5f10d47d49cd8954355fbf35eeb");
	protected static ExtentReports extent;
	protected static ExtentTest test;
	
	//String reportPath = "C:\\Users\\admin\\eclipse-workspace\\RestAssured_API_Testing\\reports\\ExtentReport.html"; 
	public static String reportPath = System.getProperty("user.dir") + "/target/extent-report.html";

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
	 public void login() {
	 test = extent.createTest("Get Login API");

		test.info("-------------------| Login to the User |----------------------");

		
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
//			// Log response in the report
//			test.pass("API Response:\n<pre>" + response+"</pre>+ statusCode");
//			test.getStatus();
//			} catch (Exception e) {
//			test.fail("❌ API call failed - " + e.getMessage());
//		}
	 
		
		 @Test(priority=2)
		 public void CompanyDetails() {
		 test = extent.createTest("Get company details");

			test.info("-------------------| User get company details |----------------------");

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
		 @Test(priority=3)
		 public void UserProjectlist() {
		 test = extent.createTest("Get User project list in Active tab");

			test.info("-------------------| Get User project list in Active tab |----------------------");

			try {
				Response response = 
						given()
						.baseUri("https://burgerking.api.nymbleup.com")
						.header("Authorization", "Bearer " + token)
						.contentType("application/json")
						.body("{\r\n"
								+ "    \"location\": \"066ac8dc-9ec2-4a09-8ac0-610b4b7b5e23\",\r\n"
								+ "    \"date\": \"2025-08-29\",\r\n"
								+ "    \"execution_type\": \"project\"\r\n"
								+ "}")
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
		 @Test(priority=4)
		 public void UserProjectformlist() {
		 test = extent.createTest("Get User Project form list in Active tab");

			test.info("-------------------| Get User project form list in Active tab |----------------------");

			try {
				Response response = 
						given()
						.baseUri("https://burgerking.api.nymbleup.com")
						.header("Authorization", "Bearer " + token)
						.contentType("application/json")
						.body("{\r\n"
								+ "    \"location\": \"066ac8dc-9ec2-4a09-8ac0-610b4b7b5e23\",\r\n"
								+ "    \"date\": \"2025-08-29\",\r\n"
								+ "    \"project\": \"694fd824-578e-490e-a991-23471ccb75d2\",\r\n"
								+ "    \"project_execution\": \"b37c8530-6db4-48a8-855c-b79980ed5aa2\"\r\n"
								+ "}")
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
		 @Test(priority=5)
		 public void UserProjectformquestionlist() {
		 test = extent.createTest("Get User Project form Question list in Active tab");

			test.info("-------------------| Get User Project form Question list in Active tab |----------------------");

			try {
				Response response = 
						given()
						.baseUri("https://burgerking.api.nymbleup.com")
						.header("Authorization", "Bearer " + token)
						.contentType("application/json")
						.body("{\r\n"
								+ "    \"location\": \"066ac8dc-9ec2-4a09-8ac0-610b4b7b5e23\",\r\n"
								+ "    \"form\": \"2199aeb8-240b-4040-a58a-c3782d365ee8\",\r\n"
								+ "    \"date\": \"2025-08-29\",\r\n"
								+ "    \"form_execution\": \"1876f42e-b0e8-4a79-9a78-ba705909b843\"\r\n"
								+ "}")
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
		 @Test(priority=6)
		 public void Getusercurrentlocation() {
		 test = extent.createTest("Get user current location");

			test.info("-------------------| Get user current location |----------------------");

			try {
				Response response = 
						given()
						.baseUri("https://api.geoapify.com")
						.header("Authorization", "Bearer " + token)
						.when()
						.get("v1/ipinfo?&apiKey=2822bc2b5cf94eb5aab6e98a047ba9dc");
						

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
		 @Test(priority = 5)
		 public void ImageUpload() {
		     test = extent.createTest("File Upload");
		     test.info("-------------------| File Upload |----------------------");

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
		 @Test(priority = 6)
		 public void ActionImageUpload() {
		     test = extent.createTest("Action Image Upload");
		     test.info("-------------------| Action Image Upload |----------------------");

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
		 @Test(priority = 7)
		 public void ActionCreation() {
		     test = extent.createTest("Action Creation");
		     test.info("-------------------| Action Creation |----------------------");

		     try {
		         String jsonBody = "{\n" +
		                 "  \"action\": {\n" +
		                 "    \"form_question_execution\": \"557736b8-1fef-4f72-9d27-915e92f984ee\",\n" +
		                 "    \"issue_description\": \"test\",\n" +
		                 "    \"resolved_description\": \"\",\n" +
		                 "    \"due_date\": \"2025-08-30\",\n" +
		                 "    \"status\": \"in_progress\"\n" +
		                 "  }\n" +
		                 "}";

		         Response response = given()
		                 .baseUri("https://burgerking.api.nymbleup.com")
		                 .header("Authorization", "Bearer " + token)
		                 .contentType("application/json")
		                 .body(jsonBody)   // ✅ send JSON directly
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

