package API_Auto;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class Location_Searchin_Project {


	@Test
		public void Location()
		{
			String token = "3130b02651e6a5f10d47d49cd8954355fbf35eeb";	
			Response response =
			given()
			.baseUri("https://burgerking.api.nymbleup.com/")
			.header("Authorization", "Bearer " + token)
			.when()
			.get("api/v1/outlet/?get_all=true&type=store")

			.then()
			.extract().response();
			System.out.println("Status Code: " + response.getStatusCode());
		    System.out.println("Status Line: " + response.getStatusLine());
		    System.out.println("Headers: " + response.getHeaders());
		    System.out.println("Body: " + response.getBody().asString());
System.out.println(response.asPrettyString());
		}
}
