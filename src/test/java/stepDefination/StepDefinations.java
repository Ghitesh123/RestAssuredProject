package stepDefination;

import static io.restassured.RestAssured.given;


import static org.junit.Assert.*;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import org.junit.Assert;

import com.serialization.Location;
import com.serialization.PojoClass;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import resource.APIResouces;
import resource.TestDataBuild;
import resource.Utils;

public class StepDefinations extends Utils{
	
	RequestSpecification reqSpec;
	ResponseSpecification resSpec;
	Response response;
	
	TestDataBuild data=new TestDataBuild();
	
	static String place_id;
	
	@Given("Add Place API payload with {string} {string} {string}")
	public void add_place_api_payload(String name, String language , String address) throws IOException {		
		reqSpec=given().spec(requestSpecification()).body(data.add_place_api_payload(name,language,address));
	}
	
	@When("user calls {string} with {string} http request")
	public void user_calls_with_http_request(String resource, String method) {
		
		resSpec=new ResponseSpecBuilder() 
				.expectStatusCode(200)
				.expectContentType(ContentType.JSON)
	            .build();
		
	if(method.equalsIgnoreCase("POST")) {
		response=reqSpec.when().post(APIResouces.valueOf(resource).getResouce());
	}else if(method.equalsIgnoreCase("GET")) {
		response=reqSpec.when().get(APIResouces.valueOf(resource).getResouce());
	}
	
	}
	
	@Then("the API call is successful with status code {int}")
	public void the_api_call_is_successful_with_status_code(Integer int1) {
	    assertEquals(response.getStatusCode(), 200);
	}
	
	@Then("{string} in response body is {string}")
	public void in_response_body_is(String key, String expectedValue) {
		
      assertEquals(getJsonPath(response, key), expectedValue);
	}
	
	@Then("verify place_id created from maps to {string} using {string}")
	public void verify_place_id_created_from_maps_to_using(String name, String resouceName) throws IOException {
	 
		place_id=getJsonPath(response, "place_id");
		System.out.println(place_id);
		reqSpec=given().spec(requestSpecification()).queryParam("place_id", place_id);
		user_calls_with_http_request(resouceName, "GET");
		String expected=getJsonPath(response, "name");
		assertEquals(name, expected);
	}
	
	@Given("delete place Payload")
	public void delete_place_payload() throws IOException {
		reqSpec=given().spec(requestSpecification()).body(data.delete_place_api_payload(place_id));
         
	}

	
}
