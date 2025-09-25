package com;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.*;

import static io.restassured.RestAssured.*;

import java.util.ArrayList;
import java.util.List;

import com.pojo.GooglePostBody;
import com.pojo.Location;
import com.pojo.responseBody;

public class SpecBuilderDemo {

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
		
		RequestSpecification request = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addQueryParam("key", "qaclick123").setContentType(ContentType.JSON).build();

		ResponseSpecification response = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();

		// post data
		responseBody res = given().log().all().spec(request).body(b).when()
				.post("/maps/api/place/add/json").then().log().all().spec(response).extract()
				.as(responseBody.class);
		// System.out.println(res);

		String placeId = res.getPlace_id();
		System.out.println(placeId);

		// get data
		String resp = given().log().all().spec(request).queryParam("place_id", placeId).when()
				.get("/maps/api/place/get/json").then().log().all().spec(response).extract().asString();

		System.out.println(resp);

		// delete data
		responseBody ress = new responseBody();
		ress.setPlace_id(placeId);

		String delRes = given().log().all().spec(request).body(ress).when()
				.post("/maps/api/place/delete/json").then().log().all().spec(response).extract()
				.asString();

		System.out.println(delRes);

		// get data
		String getResponse = given().log().all().spec(request).queryParam("place_id", placeId).when()
				.get("/maps/api/place/get/json").then().log().all().assertThat().statusCode(404).extract().asString();

		System.out.println(getResponse);

	}

}
