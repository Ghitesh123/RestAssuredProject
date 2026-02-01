package stepDefination;

import java.io.IOException;

import io.cucumber.java.Before;

public class Hooks {

	@Before("@DeleteAPI")
	public void scenarioBeforeDeleteAPI() throws IOException {
		StepDefinations s = new StepDefinations();

		if (StepDefinations.place_id == null) {

			s.add_place_api_payload("Hitesh", "eng", "lak");
			s.user_calls_with_http_request("AddPlaceAPI", "POST");
			s.verify_place_id_created_from_maps_to_using("Hitesh", "GetPlaceAPI");
		}
	}
}
