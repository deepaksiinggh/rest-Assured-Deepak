package day_3;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;



public class Query_PathParaMeter {

	@Test
	void queryAndPathParam() {
	
		given()
		     .pathParam("user", "users")
		     .queryParam("page",2)
		.when()
		   .get("https://reqres.in/api/{user}")
		.then()
		    .statusCode(200)
		;
		
	}
}
