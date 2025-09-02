package Sample;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class Sam1 {
 String id;
//	@Test(priority=1)

	void getuser()
	{

		RestAssured.baseURI="https://burgerking.api.nymbleup.com/";

		String token = "3130b02651e6a5f10d47d49cd8954355fbf35eeb";	


		RequestSpecification requestSpecification= RestAssured.given()
				//.contentType("application/json")
				.header("Authorization", "Bearer " + token);



		Response response=requestSpecification.request(Method.GET,"api/v1/users/?page=1&page_size=10&search=&is_active=&designation=");
		System.out.println(response.statusLine());

		System.out.println(response.asPrettyString());



	}

	//@Test(priority=2)
	void postUser() {

		RestAssured.baseURI="https://reqres.in/";
	//	String token = "3130b02651e6a5f10d47d49cd8954355fbf35eeb";


		RequestSpecification requestSpecification= RestAssured.given()
				.contentType("application/json")
				//.header("Authorization", "Bearer " + token)
				.body("{\r\n"
						+ "    \"name\": \"Melan morpheus\",\r\n"
						+ "    \"job\": \"leader\"\r\n"
						+ "}");

		Response response=requestSpecification.request(Method.POST,"api/users");


		System.out.println("Status Code: " + response.getStatusCode());
		System.out.println("Status Line: " + response.getStatusLine());
		System.out.println("Headers: " + response.getHeaders());
		System.out.println("Body: " + response.getBody().asString());


		
	}
	
	//@Test(priority=2)
	void UpdateUser() {
		
		
		RestAssured.baseURI="https://burgerking.api.nymbleup.com/";
		
		String token = "3130b02651e6a5f10d47d49cd8954355fbf35eeb";
		
		RequestSpecification requestSpecification= RestAssured.given()
				
				.contentType("application/json")
				.header("Authorization", "Bearer " + token)
				.body("{\r\n"
						+ "    \"users\": [\r\n"
						+ "        {\r\n"
						+ "            \"company\": \"5bfb5014-8af3-4980-90fa-5d19dcad4679\",\r\n"
						+ "            \"emp_id\": \"Testuser13@gmail.com\",\r\n"
						+ "            \"designation_id\": \"378cbec5-0065-469b-b654-34ba208b7371\",\r\n"
						+ "            \"reporting_designation\": [],\r\n"
						+ "            \"full_name\": \"Test user15\",\r\n"
						+ "            \"gender\": \"Female\",\r\n"
						+ "            \"employee_type\": \"Full Time\",\r\n"
						+ "            \"access_location_level\": [\r\n"
						+ "                4\r\n"
						+ "            ],\r\n"
						+ "            \"access_locations\": [\r\n"
						+ "                \"066ac8dc-9ec2-4a09-8ac0-610b4b7b5e23\"\r\n"
						+ "            ]\r\n"
						+ "        }\r\n"
						+ "    ],\r\n"
						+ "    \"password\": \"testpass\",\r\n"
						+ "    \"should_user_set_password\": \"no\"\r\n"
						+ "}");

		Response response=requestSpecification.request(Method.PUT,"api/v1/users/bulk-create-update/");
		System.out.println(response.statusLine());

		System.out.println(response.asPrettyString());
	}
	
	@Test	
	void UpdateUserid() {
		
	//String token = "3130b02651e6a5f10d47d49cd8954355fbf35eeb";	
	Response response =
			given()
			.baseUri("https://api.restful-api.dev/")
			.contentType("application/json")
			//.header("Authorization", "Bearer " + token)
			.body("{\r\n"
					+ "   \"name\": \"Grapes MacBook Pro 16\",\r\n"
					+ "   \"data\": {\r\n"
					+ "      \"year\": 2019,\r\n"
					+ "      \"price\": 1849.99,\r\n"
					+ "      \"CPU model\": \"Intel Core i9\",\r\n"
					+ "      \"Hard disk size\": \"1 TB\"\r\n"
					+ "   }\r\n"
					+ "}")


			.when()
			.post("objects")

			.then()

		//	.statusCode(201)
			.extract().response();



	System.out.println("Raw Response: " + response.asString());

	// ✅ Check before parsing
	if (response.asString() != null && !response.asString().isEmpty()) {
	    String id = response.jsonPath().getString("id");
	    System.out.println("Created User ID: " + id);
	    this.id = id; // store globally
	} else {
	    System.out.println("⚠️ No JSON body returned.");
	}
}
		
		

		
		

	}
	




