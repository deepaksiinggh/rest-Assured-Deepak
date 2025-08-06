package day_2;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import static io.restassured.RestAssured.*;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

public class UsingExternalJSON {

	
	@Test(priority = 1)
	
	void postDataUsingExistingJson() throws FileNotFoundException {
	File f1 = new File(".//body.json");
	FileInputStream fs = new FileInputStream(f1);
	JSONTokener json = new JSONTokener(fs);
	JSONObject student = new JSONObject(json);
	
	
	student.put("id","21" );
	student.put("name", "Deepak");
	student.put("location", "Pune");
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
	     
	     .log().all();
	;
	      
	}
	
	@Test(priority = 2)
	void delete() {
		when()
		   .post("http://localhost:3000/students/21")
		 .then()
		    .statusCode(200);
		
	}
}
