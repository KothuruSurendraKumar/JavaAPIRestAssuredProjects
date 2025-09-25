package Demo;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class APITest {

	@Test
	public void APIMethod() {
		Response response;
		response = RestAssured.get("https://reqres.in/api/users?page=2");
		String body = response.getBody().asString();
		System.out.println(body);
		String id = response.getSessionId();
		System.out.println("id "+id);
		String contentType = response.getContentType();
		System.out.println("content "+contentType);
		int statusCode = response.getStatusCode();
		String statusLine = response.getStatusLine();
		System.out.println("sts code "+statusCode);
		System.out.println("sts line"+statusLine);
		Headers headers = response.getHeaders();
		for(Header h:headers) {
			System.out.println("Key "+h.getName() + " Value "+h.getValue());
		}
		String headerName = response.getHeader("Cf-Ray");
		System.out.println("Header name of Cf-Ray :"+headerName);
		JsonPath json = response.jsonPath();
		int jsonValue = json.get("per_page");
		System.out.println(jsonValue);
		String email = json.get("data.find {it.id==12}.email");
		System.out.println(email);
		
	}
	
	//@Test
	public void APIRestAssured() {
		RestAssured.baseURI="https://reqres.in/api";
		
		String res = RestAssured.given().log().all().queryParam("page", 2).
		when().get("/users")
		.then().log().all().extract().asString();
		
		System.out.println(res);
	}
}
