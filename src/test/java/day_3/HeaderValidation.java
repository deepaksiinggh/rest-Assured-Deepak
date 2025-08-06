package day_3;

import org.testng.annotations.Test;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class HeaderValidation {
	
	@Test(priority = 1)
	void headerValidation() {
		given()
		.when()
		   .get("https://www.google.com/")
		.then()
		    .header("Content-Type","text/html; charset=ISO-8859-1")
		;
	}

	@Test(priority = 2)
	
	void headerValidation2() {
		Response res =given()
		.when()
		    .get("https://www.google.com/");
		
		
		 Headers head = res.getHeaders();
		 
		 for(Header h:head) {
			 System.out.println(h.getName() + " and value is "+ h.getValue());
		 }
		
	}
}
