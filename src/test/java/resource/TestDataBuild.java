package resource;

import static io.restassured.RestAssured.given;

import java.util.Arrays;
import java.util.List;

import com.serialization.Location;
import com.serialization.PojoClass;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;

public class TestDataBuild {

	public PojoClass add_place_api_payload(String name, String langauage, String address) {
		Location lj = new Location();
		List<String> li = Arrays.asList("shoe", "Hitesh");

		lj.setLat(-38.3834);
		lj.setLng(33.4273);

		PojoClass pj = new PojoClass();

		pj.setLocation(lj);
		pj.setAccuracy(55);
		pj.setName(name);
		pj.setPhone_number("(+91) 983 893 393");
		pj.setAddress("kalyani Nagar");
		pj.setAddress(address);
		pj.setTypes(li);
		pj.setWebsite("hitesh.com");
		pj.setLanguage(langauage);
		
		return pj;

	}
	
	public String delete_place_api_payload(String place_id) {
		return "{\r\n"
				+ "    \"place_id\": \""+place_id+"\"\r\n"
				+ "}";
	}
}
