package com;

import org.testng.annotations.Test;

import com.files.Payload;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import java.io.File;

public class FileUploadAPI {
	
	@Test
	public void createIssue() {
		RestAssured.baseURI="https://kothurusurendra98.atlassian.net/";
		//create issue
		String response = given().header("Content-Type","application/json").header("Authorization","Basic a290aHVydXN1cmVuZHJhOThAZ21haWwuY29tOkFUQVRUM3hGZkdGMEhKdjBpZ0R4M2twemFReDJtUi1mR2x2dk9Ic1BUOU52WXRsMXZzZUY0SnpXWUhkTkEzWDVWd3N5RnBycW1JRnhrcnNGUnZXWFFzUllWMlplX09EalBvRXhEV0gxOFI2ZE9NZE82TVRWblNfRVJSQm5yYVdBZDJ5TWRBVUxOaHRTa2RuN3lPWkJrX2VzVXRsWU1ybmt0dDVjZTJnWmZQUDV3aC14LVo3TEdDcz1EMTMyNjYxMw==")
		.body(Payload.getIssuePayload()).log().all()
		.when().post("rest/api/3/issue")
		.then().log().all().assertThat().statusCode(201).extract().response().asString();
		
		
		JsonPath js = new JsonPath(response);
		String id = js.get("id");
		System.out.println(id);
		
		
		
		//Add attachement
		given().pathParam("key", id)
		.header("Authorization","Basic a290aHVydXN1cmVuZHJhOThAZ21haWwuY29tOkFUQVRUM3hGZkdGMEhKdjBpZ0R4M2twemFReDJtUi1mR2x2dk9Ic1BUOU52WXRsMXZzZUY0SnpXWUhkTkEzWDVWd3N5RnBycW1JRnhrcnNGUnZXWFFzUllWMlplX09EalBvRXhEV0gxOFI2ZE9NZE82TVRWblNfRVJSQm5yYVdBZDJ5TWRBVUxOaHRTa2RuN3lPWkJrX2VzVXRsWU1ybmt0dDVjZTJnWmZQUDV3aC14LVo3TEdDcz1EMTMyNjYxMw==")
		.header("X-Atlassian-Token","no-check")
		.multiPart("file",new File("/Users/surendra.k/Desktop/Screenshot 2024-12-26 at 12.38.37 PM.png")).log().all()
		.when().post("rest/api/3/issue/{key}/attachments")
		.then().log().all().assertThat().statusCode(200);
		
		//get the issue
		given().pathParam("key", id)
		.header("Authorization","Basic a290aHVydXN1cmVuZHJhOThAZ21haWwuY29tOkFUQVRUM3hGZkdGMEhKdjBpZ0R4M2twemFReDJtUi1mR2x2dk9Ic1BUOU52WXRsMXZzZUY0SnpXWUhkTkEzWDVWd3N5RnBycW1JRnhrcnNGUnZXWFFzUllWMlplX09EalBvRXhEV0gxOFI2ZE9NZE82TVRWblNfRVJSQm5yYVdBZDJ5TWRBVUxOaHRTa2RuN3lPWkJrX2VzVXRsWU1ybmt0dDVjZTJnWmZQUDV3aC14LVo3TEdDcz1EMTMyNjYxMw==")
		.log().all()
		.when().get("rest/api/3/issue/{key}")
		.then().log().all().assertThat().statusCode(200);
	}

}
