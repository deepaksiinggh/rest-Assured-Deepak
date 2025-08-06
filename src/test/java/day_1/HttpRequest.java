package day_1;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

import org.testng.annotations.Test;

public class HttpRequest {
	int  id =20;
//	@Test(priority = 1)
//	void getUsers() {
//		when()
//		.get("https://fakestoreapi.com/products")
//		.then()
//		.statusCode(200)
//		.log().all()
//		;
//		
//	}
//@Test(priority = 2)
//void setPosts() {
//	
//	HashMap< String, String> posts =  new HashMap<String, String>();
//	posts.put("title","maggie");
//	posts.put("price","55");
//	posts.put("description","This is a maggie");
//	posts.put("category","grosery");
//	posts.put("image","http://example.com");
//	
//	 given()
//	.contentType("application/json")
//	.body(posts)
//	.when()
//	  .post("https://fakestoreapi.com/products")
//	  
//	.then()
//	  .statusCode(200)
//	  .log().all();
//	  
//	;
//		
//}
//
//@Test(priority = 3,dependsOnMethods = "setPosts")
//void getProductById() {
//	when()
//	.get("https://fakestoreapi.com/products/"+id)
//	.then()
//	.statusCode(200)
//	.log().all();
//	;
//	
//}
//@Test(priority = 4)
//void updateProductById() {
//	HashMap< String, String> posts =  new HashMap<String, String>();
//	posts.put("title","maggie");
//	posts.put("price","55");
//	posts.put("description","This is a maggie");
//	posts.put("category","grosery");
//	posts.put("image","http://deepak.com");
//	
//	given()
//	   .contentType("application/json")
//	   .body(posts)
//	.when()
//	    .get("https://fakestoreapi.com/products/"+id)
//	.then()
//	.statusCode(200)
//	.log().all();
//	;
//	  
//}


@Test
void deleteproduct() {
	when()
	.get("https://fakestoreapi.com/products/"+id)
	.then()
	  .statusCode(200);
	
}
}
