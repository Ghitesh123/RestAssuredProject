package com.serialization;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

public class SerializationDemo {


	public void testDemo() {

		RestAssured.baseURI = "https://rahulshettyacademy.com";

		Location lj = new Location();
		List<String> li = Arrays.asList("shoe", "Hitesh");

		lj.setLat(-38.3834);
		lj.setLng(33.4273);

		PojoClass pj = new PojoClass();

		pj.setLocation(lj);
		pj.setAccuracy(55);
		pj.setName("Laksh");
		pj.setPhone_number("(+91) 983 893 393");
		pj.setAddress("kalyani Nagar");
		pj.setAddress("29, side layout, cohen");
		pj.setTypes(li);
		pj.setWebsite("hitesh.com");
		pj.setLanguage("English");

		String res = given().queryParam("key", "qaclick123").header("Content-Type", "application/json").body(pj).when()
				.post("/maps/api/place/add/json").then().log().all().extract().asString();

		JsonPath json = new JsonPath(res);
		System.out.println(json.getString("scope"));
	}
}
