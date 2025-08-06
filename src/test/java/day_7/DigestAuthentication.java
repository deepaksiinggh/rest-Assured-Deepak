package day_7;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class DigestAuthentication {

	
	@Test
	void digestAuthentication() {
		given()
		  .auth().digest("postman", "password")
		.when()
		   .get("https://postman-echo.com/basic-auth")
		.then()
		   .statusCode(200)
		   .body("authenticated", equalTo(true))
		   .log().all();
		;
	}
}
