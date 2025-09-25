package stepDefinitions;

import java.io.IOException;

import io.cucumber.java.Before;

public class Hooks {

	@Before("@DeletePlace")
	public void beforeScenario() throws IOException {
		StepDefinitions s = new StepDefinitions();
		//as we using static variable placeId instead of calling that with object call with class name 
		//so no warning will we can also call with object
		if (StepDefinitions.placeId == null) {
			s.add_place_payload_with_data("Sandhya", "Heart", "Love");
			s.user_calls_with_http_request("AddPlaceAPI", "POST");
			s.verify_placeId_created_maps_with("Sandhya", "GetPlaceAPI");
			System.out.println("Hooks is executed");
		}
	}

}
