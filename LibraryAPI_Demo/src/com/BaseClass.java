package com;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.payloads.Payloads;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

public class BaseClass {

	@Test(dataProvider="getData")
	public void addBook(String isbl,String aisle) {

		RestAssured.baseURI = "http://216.10.245.166";
		String respone = given().log().all().header("Content-Type","application/json").body(Payloads.addBook(isbl,aisle)).
		when().post("/Library/Addbook.php").
		then().log().all().assertThat().statusCode(200).extract().asString();
		JsonPath js = ReusableClass.rawToJson(respone);
		String id = js.get("ID");
		System.out.println("ID "+id);
		String msg = js.get("Msg");
		Assert.assertEquals(msg, "Book Already Exists");
	}
	
	@DataProvider
	public Object[][] getData() {
		return new Object[][] {{"AED","234"},{"DSE","543"},{"URE","134"}};
	}
}
