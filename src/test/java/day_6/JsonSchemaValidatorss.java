package day_6;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import io.restassured.module.jsv.JsonSchemaValidator;

public class JsonSchemaValidatorss {

	
	@Test
	 void jsonSchemaValidator() {
		
		when()
		   .get("http://localhost:3000/book")
		.then()
		.assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath("jsonSchema.json"));
		;
	}
}
