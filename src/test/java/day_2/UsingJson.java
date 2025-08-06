package day_2;
import org.json.JSONObject;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
public class UsingJson {

	@Test(priority = 1)
	public void postDataUsingJson() {
		JSONObject student = new JSONObject();
		student.put("id","24" );
		student.put("name", "Deepak");
		student.put("location", "Rewa");
		student.put("phone", "8898989889");
		String courses[] = {"java","python"};
		student.put("course", courses);
	    
		given()
		    .contentType("application/json")
		    .body(student.toString())
		.when()
		      .post("http://localhost:3000/students")
		.then()
		   .statusCode(201)
		   .body("name",equalTo("Deepak"))
		   .header("Content-Type", "application/json")
		   .log().all();
		;
	}
	
	@Test(priority = 2)
	public void deleteJsonData() {
		given()
		.when()
		    .delete("http://localhost:3000/students/21")
	    .then()
	         .statusCode(200);
	}
	
}
