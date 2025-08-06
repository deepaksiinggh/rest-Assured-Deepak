package day_7;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class testBarearAuthentication {
	@Test
	void digestAuthentication() {
		String barearToken ="********";
		given()
		  .header("Authorization","Bearer "+barearToken)
		.when()
		   .get("https://api.github.com/user/repos")
		.then()
		   .statusCode(200)
		   .log().all();
		;
	}
	
}
