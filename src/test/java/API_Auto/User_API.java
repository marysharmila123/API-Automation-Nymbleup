package API_Auto;

import org.testng.annotations.Test;



import io.restassured.response.Response;
import jdk.internal.net.http.common.Log;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.UUID;
public class User_API  {
	
	private static UUID userId;
	




//@Test
	public void getuser()
	{
		String token = "3130b02651e6a5f10d47d49cd8954355fbf35eeb";	

		given()
		.baseUri("https://burgerking.api.nymbleup.com/")
		.header("Authorization", "Bearer " + token)
		.when()
		.get("api/v1/users/?page=1&page_size=10&search=&is_active=&designation=")

		.then()
		.statusCode(200)

		.log().all();

	}


@Test
	public void Postuser()
	{
		String token = "3130b02651e6a5f10d47d49cd8954355fbf35eeb";	



		
		Response response =
		        given()
		            .baseUri("https://burgerking.api.nymbleup.com/")
		            .contentType("application/json")
		            .header("Authorization", "Bearer " + token)
		            .body("{\r\n"
		                + "    \"users\": [\r\n"
		                + "        {\r\n"
		                + "            \"company\": \"5bfb5014-8af3-4980-90fa-5d19dcad4679\",\r\n"
		                + "            \"emp_id\": \"TestUser123@gmail.com\",\r\n"
		                + "            \"designation_id\": \"378cbec5-0065-469b-b654-34ba208b7371\",\r\n"
		                + "            \"reporting_designation\": [],\r\n"
		                + "            \"full_name\": \"Test Automation User\",\r\n"
		                + "            \"gender\": \"Female\",\r\n"
		                + "            \"employee_type\": \"Full Time\",\r\n"
		                + "            \"access_location_level\": [4],\r\n"
		                + "            \"access_locations\": [\"066ac8dc-9ec2-4a09-8ac0-610b4b7b5e23\"]\r\n"
		                + "        }\r\n"
		                + "    ],\r\n"
		                + "    \"password\": \"testpass\",\r\n"
		                + "    \"should_user_set_password\": \"no\"\r\n"
		                + "}")
		        .when()
		            .post("api/v1/users/bulk-create-update/")
		        .then()
		            .statusCode(200)
		            .extract().response();
		System.out.println(response.asPrettyString());
		String idString = response.jsonPath().getString("messages[0].id");
		System.out.println("Extracted id: " + idString);

		if (idString != null) {
		    userId = UUID.fromString(idString);
		    System.out.println("Stored UUID: " + userId);
		} else {
		    System.out.println("❌ ID not found in response!");
		    System.out.println("Status Code: " + response.getStatusCode());
		    System.out.println("Status Line: " + response.getStatusLine());
		    System.out.println("Headers: " + response.getHeaders());
		    System.out.println("Body: " + response.getBody().asString());
		    
		}
		
	}	
	

	
	
	@Test(priority=3,dependsOnMethods={"Postuser"})
	public void Updateuser()
	{
		String token = "3130b02651e6a5f10d47d49cd8954355fbf35eeb";	
		Response response =
		given()
		.baseUri("https://burgerking.api.nymbleup.com/")
		.contentType("application/json")
		//.pathParam("userId", userId)
		.header("Authorization", "Bearer " + token)
		.body("{\r\n"
				+ "    \"users\": [\r\n"
				+ "        {\r\n"
			//	+ "            \"company\": \"5bfb5014-8af3-4980-90fa-5d19dcad4679\",\r\n"
			+ "            \"emp_id\": \"TestUser123@gmail.com\",\r\n"
			//	+ "            \"designation_id\": \"378cbec5-0065-469b-b654-34ba208b7371\",\r\n"
				+ "            \"id\": \"" + userId + "\",\r\n"
				+ "            \"full_name\": \"Test Automation User update\",\r\n"
			//	+ "            \"alias\": null,\r\n"
			//	+ "            \"gender\": \"Female\",\r\n"
			//	+ "            \"employee_type\": \"Full Time\",\r\n"
				//+ "            \"email\": \"dummyTestUser1234@gmail.com\",\r\n"
			//	+ "            \"phone_number\": null,\r\n"
				//+ "            \"reporting_designation\": [],\r\n"
				//+ "            \"status\": \"pending\",\r\n"
			//	+ "            \"access_location_level\": [\r\n"
			//	+ "                4\r\n"
			//	+ "            ],\r\n"
			//	+ "            \"access_locations\": [\r\n"
				//+ "                \"066ac8dc-9ec2-4a09-8ac0-610b4b7b5e23\"\r\n"
				+ "            ]\r\n"
				+ "        }\r\n"
				+ "    ]\r\n"
				+ "}")
		.when()
		.patch("api/v1/users/bulk-create-update/{userId}")

		.then()
       // .statusCode(200)
        .extract().response();
		System.out.println("Status Code: " + response.getStatusCode());
		System.out.println("Body: " + response.getBody().asString());
}}


