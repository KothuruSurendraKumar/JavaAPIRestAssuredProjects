package resources;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Utils {
	public static RequestSpecification request;

	public RequestSpecification requestSpecification() throws IOException {
		if (request == null) {
			PrintStream log = new PrintStream(new File("logging.txt"));
			// RestAssured.baseURI = "https://rahulshettyacademy.com";
			request = new RequestSpecBuilder().setBaseUri(getProperties("baseURL")).addQueryParam("key", "qaclick123")
					.setContentType(ContentType.JSON).addFilter(RequestLoggingFilter.logRequestTo(log))
					.addFilter(ResponseLoggingFilter.logResponseTo(log)).build();
			return request;
		}
		return request;

	}

	public static String getProperties(String key) throws IOException {
		Properties props = new Properties();
		FileInputStream fis = new FileInputStream(
				System.getProperty("user.dir") + "//src//test//java//resources//global.properties");
		props.load(fis);
		return props.getProperty(key);
	}
	
	public String getJsonKey(Response response,String key) {
		String ress = response.asString();
		JsonPath js = new JsonPath(ress);
		return js.get(key).toString();
	}

}
