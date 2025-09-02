package API_Auto;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import static org.testng.Assert.assertEquals;

import java.util.UUID;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class PauseProjectAdd {
	private static UUID userId;


	@Test(priority=1)
	public void PauseProject() throws InterruptedException
	{
		String token = "3130b02651e6a5f10d47d49cd8954355fbf35eeb";	
		Response response =
				given()
				.baseUri("https://burgerking.api.nymbleup.com/")
				.contentType("application/json")
				.header("Authorization", "Bearer " + token)
				.body("{\r\n"
						+ "    \"execution_setup\": \"f868e086-5500-4fdd-8253-4740686d3495\",\r\n"
						+ "    \"start_date\": \"2025-08-30\",\r\n"
						+ "    \"end_date\": \"2025-08-31\",\r\n"
						+ "    \"locations\": [\r\n"
						+ "        \"066ac8dc-9ec2-4a09-8ac0-610b4b7b5e23\"\r\n"
						+ "    ]\r\n"
						+ "}")

				.when()
				.post("api/v1/tasks/disable_project/bulk/disable/")

				.then()



		            .statusCode(201)
		            .extract().response();
		System.out.println(response.asPrettyString());
		String idString = response.jsonPath().getString("");
		//System.out.println("Extracted id: " + idString);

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
	//@Test(priority=2)
	public void UpdatePauseProject() throws InterruptedException
	{
		String token = "3130b02651e6a5f10d47d49cd8954355fbf35eeb";	
		Response response =
				given()
				.baseUri("https://burgerking.api.nymbleup.com/")
				.contentType("application/json")
				.pathParam("id", "7f4edb43-b87a-4d12-94fb-082e52098a8e/")
				.header("Authorization", "Bearer " + token)
				.body("{\r\n"
						+ "    \"start_date\": \"2025-09-02\",\r\n"
						+ "    \"end_date\": \"2025-09-09\",\r\n"
						+ "    \"status\": \"paused\"\r\n"
						+ "}")

				.when()
				.patch("/api/v1/tasks/disable_project/{id}")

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
	
}