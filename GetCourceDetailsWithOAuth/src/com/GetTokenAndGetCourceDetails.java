package com;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.testng.Assert;

import com.pojo.Api;
import com.pojo.GetCourseDetails;
import com.pojo.Mobile;
import com.pojo.webAutomation;

public class GetTokenAndGetCourceDetails {

	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] cources = {"Rest Assured Automation using Java","SoapUI Webservices testing"};
		RestAssured.baseURI = "https://rahulshettyacademy.com/oauthapi";
		
		//get the token
//		String response = given().log().all().multiPart("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
//		.multiPart("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
//		.multiPart("grant_type", "client_credentials")
//		.multiPart("scope", "trust")
//		.when().post("oauth2/resourceOwner/token")
//		.then().log().all().assertThat().statusCode(200).extract().asString();
		
		String response = given().log().all().multiPart("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
				.formParams("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
				.formParams("grant_type", "client_credentials")
				.formParams("scope", "trust")
				.when().post("oauth2/resourceOwner/token")
				.then().log().all().assertThat().statusCode(200).extract().asString();
		
		JsonPath js = ReusableClass.rawToJson(response);
		String token = js.get("access_token");
		System.out.println("token :"+token);
		
		//get the course details with token
		
		GetCourseDetails courseDetails = given().queryParam("access_token", token).log().all()
		.when().get("/getCourseDetails")
		.then().log().all().assertThat().statusCode(401).extract().as(GetCourseDetails.class);
		
		System.out.println(courseDetails.getLinkedIn());
		System.out.println(courseDetails.getInstructor());
		
		//get the  price of  course title of SoupUI
		System.out.println(courseDetails.getCourses().getApi().get(1).getCourseTitle());
		
		int apiSize = courseDetails.getCourses().getApi().size();
		for(int i=0;i<apiSize;i++) {
			String courseTitle = courseDetails.getCourses().getApi().get(i).getCourseTitle();
			if(courseTitle.contains("SoapUI")) {
				String price = courseDetails.getCourses().getApi().get(i).getPrice();
				System.out.println("Price of SoapUI :"+price);
				break;
			}
		}
		
		//get all course titles of web automation
		
		List<webAutomation> web = courseDetails.getCourses().getWebAutomation();
		
		for(int i=0;i<web.size();i++) {
			System.out.println("Cources of web automation "+web.get(i).getCourseTitle());
		}
		ArrayList<String> actual = new ArrayList<String>();
		List<Api> api = courseDetails.getCourses().getApi();
		for(int i=0;i<api.size();i++) {
			System.out.println("API cources "+api.get(i).getCourseTitle());
			actual.add(api.get(i).getCourseTitle());
		}
		
		List<String> expected = Arrays.asList(cources);
		Assert.assertTrue(actual.equals(expected));
		
		
		

	}

}
