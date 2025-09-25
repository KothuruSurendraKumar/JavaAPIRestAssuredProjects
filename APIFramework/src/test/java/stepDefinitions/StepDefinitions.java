package stepDefinitions;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import pojo.GooglePostBody;
import pojo.Location;
import resources.APIResource;
import resources.TestDataBuild;
import resources.Utils;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class StepDefinitions extends Utils{
	ResponseSpecification response;
	RequestSpecification res;
	Response ress;
	TestDataBuild data = new TestDataBuild();
	public static String placeId;
	
	@Given("Add Place Payload") 
	public void add_place_payload(DataTable dataTable) throws IOException {
		List<Map<String,String>> rowData = dataTable.asMaps(String.class,String.class);
		for(Map<String,String> row : rowData) {
			String name = row.get("name");
			String address = row.get("address");
			String language = row.get("language");
			res = given().spec(requestSpecification()).body(data.addPlacePayload(name,language,address));
		}
		
		
	}
	
	@Given("Add Place Payload {string} {string} {string}") 
	public void add_place_payload_with_data(String name,String address,String language) throws IOException {
		res = given().spec(requestSpecification()).body(data.addPlacePayload(name,language,address));
	}
	
	@When("user calls {string} with {string} http request")
	public void user_calls_with_http_request(String resou,String method) {
		APIResource apiResource = APIResource.valueOf(resou);
		System.out.println("API resource"+apiResource.getResource());
		
		response = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
		if(method.equalsIgnoreCase("post")) {
		ress = res.when()
				.post(apiResource.getResource()).then().spec(response).extract().response();
		}else if(method.equalsIgnoreCase("get")) {
			ress = res.when()
					.get(apiResource.getResource()).then().spec(response).extract().response();
		}
	}
	
	@Then("the API call got success with {string} status code")
	public void the_api_call_got_success_with_status_code(String s) {
		assertEquals(ress.getStatusCode(),200);
		System.out.println(ress.getStatusCode());
	}
	
	@Then("{string} in response body is {string}")
	public void in_response_body_is(String key,String expectedvalue) {
		assertEquals(getJsonKey(ress,key),expectedvalue);
	}
	
	@Then("verify placeId created maps {string} with {string}")
	public void verify_placeId_created_maps_with(String name,String respo) throws IOException {
		placeId = getJsonKey(ress,"place_id");
		System.out.println(placeId);
		res = given().spec(requestSpecification()).queryParam("place_id", placeId);
		user_calls_with_http_request(respo,"GET");
		String actualName = getJsonKey(ress,"name");
		assertEquals(actualName,name);
	}
	
	@Given("Add Delete Payload")
	public void add_delete_payload() throws IOException {
		res = given().spec(requestSpecification()).body(data.getDeletePayload(placeId));
	}

}
