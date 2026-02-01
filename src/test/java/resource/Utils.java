package resource;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Utils {

	public static RequestSpecification reqSpec;
	
	public  RequestSpecification requestSpecification() throws IOException {
		
		if(reqSpec==null) {
		PrintStream log=new PrintStream(new FileOutputStream("logging.txt"));
		 reqSpec=new RequestSpecBuilder()
					.setBaseUri(getGlobalValue("base_url"))
					.setContentType(ContentType.JSON)
					.addQueryParam("key", "qaclick123")
					.addFilter(RequestLoggingFilter.logRequestTo(log))
					.addFilter(ResponseLoggingFilter.logResponseTo(log))
					.build();
		 return reqSpec;

		}
		 return reqSpec;
	}
	
	
	public static String getGlobalValue(String key) throws IOException {
		
		Properties prop=new Properties();
		FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"/src/test/java/resource/global.properties");
		prop.load(fis);
		return prop.getProperty(key);
		
	}
	
	public static String getJsonPath(Response response,String key) {
	String res=	response.asString();
		JsonPath js=new JsonPath(res);
		return js.get(key).toString();
	}
}
