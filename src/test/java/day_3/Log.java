package day_3;
import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

public class Log {

	@Test
	void allTypeOfLogs() {
		given()
		   
		.when()
		    .get("https://reqres.in/api/users/2")
		.then()
		    .log().body()
		    .log().cookies()
		    .log().headers()
		;
	}
}
