package day_2;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import java.util.HashMap;
import org.testng.annotations.Test;



public class usingHashMap {

	@Test(priority = 1)
	public void postDataUsingHashMap() {
		HashMap<String, Object> student = new HashMap<>();
		student.put("id","21" );
		student.put("name", "Deepak");
		student.put("location", "Pune");
		student.put("phone", "8898989889");
		String courses[] = {"java","python"};
		student.put("course", courses );
		
		given()
		  .contentType("application/json")
		  .body(student)
		.when()
		  .post("http://localhost:3000/students")
		 .then()
		   .statusCode(201)
		   .body("name", equalTo("Deepak"))
		   .header("Content-Type", "application/json")
		   .log().all();
		
		
	}
	
	@Test(priority = 2)
	
	void deleteStudent() {
		given()
		.when()
		    .delete("http://localhost:3000/students/21")
		.then()
		    .statusCode(200)
		;
	}
}
