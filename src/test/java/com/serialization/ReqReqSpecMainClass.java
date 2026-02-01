package com.serialization;


import com.serialization.*;
import com.serialization.spec.builder.SpecBuilder;

import groovyjarjarpicocli.CommandLine.Spec;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static io.restassured.RestAssured.*;

import java.util.Arrays;
import java.util.List;


public class ReqReqSpecMainClass {
	
	public static PojoClass getPojoClass() {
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
		return pj;                       }
	
public static RequestSpecification requestSpec() {
		
		RequestSpecification reqSpec=new RequestSpecBuilder()
		.setBaseUri("https://rahulshettyacademy.com")
		.setContentType(ContentType.JSON)
		.addQueryParam("key", "qaclick123")
		.build();
		return reqSpec;
	}
	
public static ResponseSpecification responseSpec() {
	
	ResponseSpecification resSpec=new ResponseSpecBuilder()
			.expectStatusCode(200)
			.expectContentType(ContentType.JSON)
            .build();
	return resSpec;
	
}

	public void testDemod1() {
		
		given().spec(SpecBuilder.requestSpec())
		.body(getPojoClass()).when().post("/maps/api/place/add/json")
		.then().spec(ReqReqSpecMainClass.responseSpec()).extract().asString();
	}
}
