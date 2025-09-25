package com;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

import java.util.ArrayList;
import java.util.List;

import com.pojo.GooglePostBody;
import com.pojo.Location;
import com.pojo.responseBody;

public class GoogleAPI {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		GooglePostBody b = new GooglePostBody();
		b.setAccuracy(50);
		b.setName("KING KOHILI");
		b.setPhone_number("6968396");
		b.setAddress("3-98A,sfnjafnjan");
		b.setWebsite("https://www.king.com");
		b.setLanguage("French");
		List<String> listTypes = new ArrayList<>();
		listTypes.add("shoe park");
		listTypes.add("Shoe");
		b.setTypes(listTypes);
		Location l = new Location();
		l.setLat(-34.5678);
		l.setLng(34.5678);
		b.setLocation(l);

		RestAssured.baseURI = "https://rahulshettyacademy.com";

		// post data
		responseBody res = given().log().all().queryParam("key", "qaclick123").body(b).when()
				.post("/maps/api/place/add/json").then().log().all().assertThat().statusCode(200).extract()
				.as(responseBody.class);
		// System.out.println(res);

		String placeId = res.getPlace_id();
		System.out.println(placeId);

		// get data
		String response = given().log().all().queryParam("key", "qaclick123").queryParam("place_id", placeId).when()
				.get("/maps/api/place/get/json").then().log().all().assertThat().statusCode(200).extract().asString();

		System.out.println(response);

		// delete data
		responseBody ress = new responseBody();
		ress.setPlace_id(placeId);

		String delRes = given().log().all().queryParam("key", "qaclick123").body(ress).when()
				.post("/maps/api/place/delete/json").then().log().all().assertThat().statusCode(200).extract()
				.asString();

		System.out.println(delRes);

		// get data
		String getResponse = given().log().all().queryParam("key", "qaclick123").queryParam("place_id", placeId).when()
				.get("/maps/api/place/get/json").then().log().all().assertThat().statusCode(404).extract().asString();

		System.out.println(getResponse);

	}

}
