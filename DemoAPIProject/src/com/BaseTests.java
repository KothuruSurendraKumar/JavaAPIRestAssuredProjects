package com;

import io.restassured.RestAssured;
import io.restassured.config.HttpClientConfig;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.Assert;

import com.reusable.ReUsableClass;

import files.payloads;

/*
 * 3 keywords 
 * given() - All input data
 * When() - response and API method
 * Then() - validate response code
 */

public class BaseTests {

	public static void main(String[] args) throws IOException {

		RestAssured.baseURI = "https://rahulshettyacademy.com";
		String address = "790 winter walk, USA";
		given().config(config().httpClient(HttpClientConfig.httpClientConfig().setParam("http.connection.timeout", 5000)
				.setParam("http.socket.timeout", 10000))).when().get("/uri").then().statusCode(200).extract();
		//get json file from another class
//		String response1 = given().log().all().queryParam("key", "qaclick123").header("Content_Type", "application/json")
//				.body(payloads.addPlace())
//				.when().post("maps/api/place/add/json")
//				.then().log().all().assertThat().statusCode(200).body("scope", equalTo("APP")).header("Server", containsString("Apache"))
//				.extract().asString();
		//get json object from external file
		String response = given().log().all().queryParam("key", "qaclick123").header("Content_Type", "application/json")
				.body(getStringFromJson(System.getProperty("user.dir")+"//data_files//place.json"))
				.when().post("maps/api/place/add/json")
				.then().log().all().assertThat().statusCode(200).body("scope", equalTo("APP")).header("Server", containsString("Apache"))
				.extract().asString();
		
		System.out.println("Response "+response);
		
		//Need to get place is from response
		//JsonPath which converts String into json and we get specific value
		JsonPath js = ReUsableClass.stringToJson(response);
		String placeId = js.getString("place_id");
		System.out.println(placeId);
		
		//update the address
		String updatedResponse = given().log().all().queryParam("key", "qaclick123").header("Content_Type", "application/json")
		.body(payloads.updatePlace(placeId,address))
		.when().put("maps/api/place/update/json")
		.then().log().all().assertThat().statusCode(200).body("msg",containsString("successfully updated")).extract().asString();
		
		System.out.println("Updated Response "+updatedResponse);
		
		//get the response after updating
		String getResponse = given().log().all().queryParam("key", "qaclick123").queryParam("place_id", placeId)
		.when().get("/maps/api/place/get/json")
		.then().log().all().assertThat().statusCode(200).body("address", equalTo(address)).extract().asString();
		
		System.out.println("Get "+getResponse);
		JsonPath jss = ReUsableClass.stringToJson(getResponse);
		
		String actualAddress = jss.getString("address");
		System.out.println("New "+actualAddress);
		Assert.assertEquals(actualAddress, address);
		
		
		

	}
	
	public static String getStringFromJson(String path) throws IOException {
		return new String(Files.readAllBytes(Paths.get(path)));
	}

}
