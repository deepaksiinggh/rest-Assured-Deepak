package day_2;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
public class UsingPOJOClass {

	
//	@Test(priority = 1)
	void postUsingPOJO() {
	    PoJo_PostRequest data = new PoJo_PostRequest();
	    data.setId("21");
	    data.setName("Deepak");
	    data.setLocation("Pune");
	    data.setPhone("9294545454");
	    String[] courses = {"java", "python"};
	    data.setCourses(courses);

	    given()
	        .contentType("application/json")
	        .body(data)
	        .log().all()
	    .when()
	        .post("http://localhost:3000/students")
	    .then()
	        .statusCode(201)
	        .body("name", equalTo("Deepak"))
	        .log().all();
	}

	
	@Test(priority = 2)
	void delete() {
		
		when()
		   .delete("http://localhost:3000/students/21")
		.then()
		  .statusCode(200);
		;
	}
	
}
