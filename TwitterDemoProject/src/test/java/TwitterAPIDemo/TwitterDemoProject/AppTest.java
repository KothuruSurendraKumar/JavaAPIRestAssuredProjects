package TwitterAPIDemo.TwitterDemoProject;

import org.testng.annotations.Test;

import com.github.scribejava.apis.TwitterApi;
import com.github.scribejava.core.builder.ServiceBuilder;
import com.github.scribejava.core.model.OAuth1AccessToken;
import com.github.scribejava.core.oauth.OAuth10aService;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

//import static org.junit.jupiter.api.Assertions.assertTrue;

//import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class AppTest {

	@Test
	public void baseTest() {
		RestAssured.baseURI = "https://api.twitter.com/2/";
		String token = "AAAAAAAAAAAAAAAAAAAAAG1k1AEAAAAA3YyMWydTeid2ieRyHPVbYei2YgI%3DF1MIOQuHNvea5mqxBvnOTxyWyZgfucBPaZAEWG4anNDBdz1yKZ";
		String consumerKey = "9OfM4DWgBjtIr2d50EdBYDd4X";
		String consumerSecret = "evG6DJartTwi0rsDoXnMqyCJwMs32jaVvG7SgTqyi6ZSdo2ky2";
		String accessToken = "1920042268758888448-F5qjTgNyXgeuarFPmenePlro49rqUf";
		String tokenSecret = "nZScJuDuZNz7AssN9NkqqDOugeZALfKXHNgfnTKR336HS";
		
//		OAuth10aService service = new ServiceBuilder(consumerKey)
//                .apiSecret(consumerSecret)
//                .build(TwitterApi.instance());
//		
//		OAuth1AccessToken token = new OAuth1AccessToken(accessToken, tokenSecret);
//
//        // Generate signed request
//        var request = new com.github.scribejava.core.model.OAuthRequest(
//                com.github.scribejava.core.model.Verb.POST,
//                "https://api.twitter.com/1.1/statuses/update.json"
//        );
//
//        request.addParameter("status", "Hello Twitter!");
//
//        service.signRequest(token, request);
//        String res = given().log().all().headers(request.getHeaders()).contentType("application/json").body("{\"text\":\"This is a test tweet from API\"}")
//		.when().post("/tweets")
//		.then().log().all().assertThat().statusCode(201).extract().asString();
		
		String res = given().log().all().auth().oauth2(token).contentType("application/json").body("{\"text\":\"This is a test tweet from API\"}")
		.when().post("/tweets")
		.then().log().all().assertThat().statusCode(201).extract().asString();
	
		System.out.println("response "+res);
		
	}
	
}
