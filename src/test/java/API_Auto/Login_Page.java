package API_Auto;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import static org.testng.Assert.assertEquals;

import java.util.UUID;

import org.testng.annotations.Test;

import io.restassured.response.Response;
public class Login_Page {

	@Test
	public void Login()
	{
		String token = "3130b02651e6a5f10d47d49cd8954355fbf35eeb";	

		Response response =
		        given()
		            .baseUri("https://burgerking.api.nymbleup.com/")
		            .contentType("application/json")
		            .header("Authorization", "Bearer " + token)
		            .body(""
		            		+ "{\r\n"
		            		+ "    \"email\": \"admin@nymbleup.com\",\r\n"
		            		+ "    \"password\": \"Testpass4321*\"\r\n"
		            		+ "}")
		        .when()
		            .post("api/v1/users/login/")
		        .then()
		            .statusCode(200)
		            .extract().response();
		System.out.println(response.asPrettyString());



		    System.out.println("Status Code: " + response.getStatusCode());
		    System.out.println("Status Line: " + response.getStatusLine());
		    System.out.println("Headers: " + response.getHeaders());
		    System.out.println("Body: " + response.getBody().asString());
		    
		}
	
}
