package com.reusable;

import io.restassured.path.json.JsonPath;

public class ReUsableClass {
	
	public static JsonPath stringToJson(String response) {
		JsonPath js = new JsonPath(response);
		return js;
	}

}
