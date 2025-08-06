package day_8;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

public class UpdatteUser {

	@Test
	void updateUserDetails(ITestContext context) {
		Faker faker = new Faker();
		JSONObject data = new JSONObject();
		data.put("name",faker.name().fullName());
		data.put("gender","male");
		data.put("email",faker.internet().emailAddress());
		data.put("status","Active");
		
		
		String token = "50ddca4bab033a624064983cb67e9be6959189160f28c271da8d18f7be2aca6c";
		int id =(int) context.getAttribute("user_id");
		given()
		 .headers("Authorization", "Bearer " + token)
		 .pathParam("id", id)
		 .body(data.toString())
		.when()
		   .get("https://gorest.co.in/public/v2/users/{id}")
		.then()
		    .statusCode(200)
		    .log().all();
		;
	}
}
