package day_7;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

public class ApiKeyAuthentication {

	
	@Test
	void apiKeyAuth() {
		given()
		   .queryParam("appid","*******")
		   .queryParam("q","Delhi")
		   .queryParam("units","metric")
		   .queryParam("cnt","7")
		   .pathParam("subUrl", "data/2.5/forecast")
		.when()
		   .get("https://api.openweathermap.org/{subUrl}")
		.then()
		      .statusCode(200)
		      .log().all();
		;
	}
}
