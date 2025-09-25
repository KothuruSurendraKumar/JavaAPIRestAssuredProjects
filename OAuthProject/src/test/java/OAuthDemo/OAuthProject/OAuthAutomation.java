package OAuthDemo.OAuthProject;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

import org.json.JSONObject;
import org.testng.annotations.Test;

public class OAuthAutomation {
	
	@Test
	public void getCourceDetails() {
		RestAssured.baseURI = "https://rahulshettyacademy.com/oauthapi";
		
		String response = given().log().all().formParam("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
		.formParam("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
		.formParam("grant_type", "client_credentials")
		.formParam("scope", "trust").when()
		.post("/oauth2/resourceOwner/token")
		.then().log().all()
		.statusCode(200)
		.extract().asString();
		
		System.out.println("Response "+response);
		
		JSONObject json = new JSONObject(response);
		String token = json.getString("access_token");
		System.out.println("Token "+token);
		
		String cources = given().log().all().urlEncodingEnabled(false).queryParam("access_token", token).when()
		.get("/getCourseDetails")
		.then().log().all()
		.statusCode(401).extract().asString();
		
		System.out.println("COurces "+cources);
	}

}
