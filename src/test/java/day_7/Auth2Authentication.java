package day_7;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;
public class Auth2Authentication {

	@Test
	void auth2Authentication() {
		given()
		    .auth().oauth2("********")
		.when()
		    .get("https://api.github.com/user/repos")
		.then()
		    .statusCode(200)
		  
		;
	}
}
