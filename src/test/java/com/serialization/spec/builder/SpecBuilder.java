package com.serialization.spec.builder;

import java.util.Arrays;
import java.util.List;

import com.serialization.Location;
import com.serialization.PojoClass;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class SpecBuilder {

	
	public static RequestSpecification requestSpec() {
		
		RequestSpecBuilder reqSpec=new RequestSpecBuilder();
		reqSpec.setBaseUri("https://rahulshettyacademy.com");
		reqSpec.setContentType(ContentType.JSON);
		reqSpec.addQueryParam("key", "qaclick123");
		return reqSpec.build();
	}
}
