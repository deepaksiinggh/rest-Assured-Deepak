package day_3;
import static io.restassured.RestAssured.*;

import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.response.Response;


public class cookiesValidation {

	@Test(priority = 1)
	void cookiesValidation() {
		
		given()
		    
		.when()
		   .get("https://www.google.com/")
		.then()
		  .cookie("AEC","AVh_V2iZu4dJAzTR-mpsgSSP80CGNhqrXuATMA043OcrkOKfD39BUMpcRqA")
		  .log().all();
		;
	}
	
	@Test(priority = 2)
	void getCookieInfo() {
		
		
	Response res = 	given()
		.when()
		  .get("https://www.google.com/");
		  
		
		Map<String, String> cookies_Value = res.getCookies();
		
		for(String key :cookies_Value.keySet())
		   System.out.println( key+" "+res.getCookie(key));
	}
	
}
