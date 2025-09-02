package LMS;
import org.testng.annotations.Test;



import io.restassured.response.Response;
import jdk.internal.net.http.common.Log;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.UUID;



public class LearningDashboard {
	private static UUID learningId;
private static String token = ("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ0b2tlbl90eXBlIjoiYWNjZXNzIiwiZXhwIjoxNzU4ODkwMzk0LCJpYXQiOjE3NTYyOTgzOTQsImp0aSI6ImU2NDhlNjIwMjdlODQyMDJhNjMyY2Q0N2JkM2Q1OGU5IiwidXNlcl9lbWFpbCI6InNpbm9ubmFzQG55bWJsZXVwLmNvbSJ9.jGTIalCB9YZbaYH02tDlNvajiyfyiphHTfPYx_Sb3ok");


@Test(priority=1)
public void getlearninglistdashboard()
{
	System.out.println("-------------------| Learining dashboard lists Learning |----------------------");
	
	given()
	.baseUri("https://uat-app.api.nymbleup.com")
	.header("Authorization", "Bearer " + token)
	.when()
	.get("/api/v1/lms/learning/?learning_published=true&page=1&page_size=10")
	.then()
	
.statusCode(200)
	.log().all();
	}


@Test(priority=2)
public void getdesignation()
{
	System.out.println("-------------------| List Designation in Create learning page |----------------------");
	given()
	.baseUri("https://uat-app.api.nymbleup.com/")
	.header("Authorization", "Bearer " + token)
	.when()
	.get("api/v1/lms/course-mapping/list-designations/")
	.then()
	
.statusCode(200)
	.log().all();
	}

@Test(priority = 3)
public void postlearning() {
	System.out.println("-------------------| Create learning |----------------------");
    Response response =
        given()
            .baseUri("https://uat-app.api.nymbleup.com/")
            .header("Authorization", "Bearer " + token)
            .contentType("application/json")
            .body("{\r\n"
                + "  \"name\": \"Automate learning07\",\r\n"
                + "  \"description\": \"AI description\",\r\n"
                + "  \"step_setting\": \"linear_attempts\",\r\n"
                + "  \"designations_ids\": [\r\n"
                + "    \"9c620aab-f96c-47b9-959f-b973f42eec1e\",\r\n"
                + "    \"210a9c46-3851-4190-afa4-b1675f854565\"\r\n"
                + "  ]\r\n"
                + "}")
        .when()
            .post("api/v1/lms/learning/")
        .then()
           // .statusCode(201)
            .extract().response();

    System.out.println("Response: " + response.asPrettyString());

    // Extract id from response
    String idString = response.jsonPath().getString("id"); 
    if (idString == null) {
        idString = response.jsonPath().getString("messages[0].id"); // fallback
    }

    if (idString != null) {
        learningId = UUID.fromString(idString);
        System.out.println("Stored UUID: " + learningId);
    } else {
        System.out.println("❌ ID not found in response!");
    }
    String errorMessage = response.jsonPath().getString("name");
    if (errorMessage != null) {
        System.out.println("⚠️ Validation Message: " + errorMessage);
    }
}

@Test(priority = 4, dependsOnMethods = "postlearning")
public void updateLearning() {
	System.out.println("-------------------| Update learning |----------------------");
    Response response1 =
        given()
            .baseUri("https://uat-app.api.nymbleup.com/")
            .header("Authorization", "Bearer " + token)
            .contentType("application/json")
            .pathParam("id", learningId.toString())
            .body("{\r\n"
                + "  \"name\": \"Updated Learning\",\r\n"
                + "  \"description\": \"Updated description\",\r\n"
                + "  \"step_setting\": \"linear_attempts\",\r\n"
                + "  \"designations_ids\": [\r\n"
                + "    \"9c620aab-f96c-47b9-959f-b973f42eec1e\",\r\n"
                + "    \"210a9c46-3851-4190-afa4-b1675f854565\"\r\n"
                + "  ]\r\n"
                + "}")
        .when()
            .patch("api/v1/lms/learning/{id}") // ✅ use PUT, not PATCH
        .then()
            .statusCode(200)
            .extract().response();

    System.out.println("Update Response: " + response1.asPrettyString());
}
@Test(priority=5)
public void getfunction()
{
	System.out.println("-------------------| List functions in Activity page |----------------------");
	given()
	.baseUri("https://uat-app.api.nymbleup.com/")
	.header("Authorization", "Bearer " + token)
	.when()
	.get("api/v1/lms/function/")
	.then()
	
.statusCode(200)
	.log().all();
	}
@Test(priority=6)
public void getmappedfunction()
{
	System.out.println("-------------------| Get mapped function to the learning |----------------------");
	Response response2=
	given()
	.baseUri("https://uat-app.api.nymbleup.com/")
	.header("Authorization", "Bearer " + token)
    .pathParam("id", learningId.toString())
	.when()

    .get("api/v1/lms/learning/{id}") // ✅ use PUT, not PATCH
.then()
    .statusCode(200)
    .extract().response();

System.out.println("Update Response: " + response2.asPrettyString());
String idString = response2.jsonPath().getString("id"); 
if (idString == null) {
    idString = response2.jsonPath().getString("messages[0].id"); // fallback
}

if (idString != null) {
    learningId = UUID.fromString(idString);
    System.out.println("Stored UUID: " + learningId);
} else {
    System.out.println("❌ ID not found in response!");
}
String errorMessage = response2.jsonPath().getString("name");
if (errorMessage != null) {
    System.out.println("⚠️ Validation Message: " + errorMessage);
}
}

}



