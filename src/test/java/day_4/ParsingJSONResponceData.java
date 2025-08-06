package day_4;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class ParsingJSONResponceData {

//	@Test(priority = 1)
	void testJSONResponce() {
		given()
		    .contentType("ContentType.JSON")
		.when()
		    .get("http://localhost:3000/book")
		.then()
		 .statusCode(200)
	        .body("[3].title", equalTo("The Lord of the Rings"))
	        .log().all();
		;
	}
	
	
//	@Test
	void testJsonResponce2() {
		Response res=given()
		   .contentType("ContentType.JSON")
		.when()
		   .get("http://localhost:3000/book");
		
		
		Assert.assertEquals(res.getStatusCode(),200);
		Assert.assertEquals(res.getHeader("Content-Type"), "application/json");
		String bookName = res.jsonPath().get("[3].title");
		Assert.assertEquals(bookName,"The Lord of the Rings");
		
	}
	
	// validate the bookName


//	    @Test
	    void testJsonResponce3() {

	        Response res = given()
	                          .contentType(ContentType.JSON)
	                      .when()
	                          .get("http://localhost:3000/book");

	        JSONArray books = new JSONArray(res.getBody().asString());

	        boolean isBookPresent =false;
	        for (int i = 0; i < books.length(); i++) {
	            JSONObject book = books.getJSONObject(i);
	            String title = book.getString("title");
	           if(title.equals("The Lord of the Rings")) {
	        	   isBookPresent=true;
	        	   break;
	           }
	        	   
	        }
             Assert.assertEquals(isBookPresent, true);
	    }
	    
	    // sum of all price
	    
	    
	    @Test
	    void sumOfAllPrice() {
	    	Double realTotal = 526.0;
	    	
	        Response res =given()
	        		         .contentType(ContentType.JSON)
	        		      .when()
	        		          .get("http://localhost:3000/book");
	        
	        
	        JSONArray bookArr = new JSONArray(res.getBody().asString());
	        Double totalPrice =0.0;
	        for(int i=0;i<bookArr.length();i++) {
	        	JSONObject obj = bookArr.getJSONObject(i);
	        	Double price = obj.getDouble("price");
	        	totalPrice+=price;
	        }
	        
	        System.out.println(totalPrice);
	        Assert.assertEquals(realTotal, totalPrice,"Price not mached");
	    }
	
	    	   
	    
	 
	    
	    
	}



