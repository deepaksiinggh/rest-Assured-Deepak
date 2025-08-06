package day_5;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import java.io.File;
import org.testng.annotations.Test;

public class FileUpload {

	// single file
	@Test
	void singleFileUpload() {
		File fs = new File("D:\\Notes\\AutomationNotes\\sample1.txt");
		given()
		   .multiPart("file",fs)
		   .contentType("multipart/form-data")
		.when()
		      .post("http://localhost:8080/uploadFile")
		.then()
		      .body("size",equalTo(21))
		;
		
	}
	
	
	void multiFileUpload() {
		File fs1 = new File("D:\\Notes\\AutomationNotes\\sample1.txt");
		File fs2 = new File("D:\\Notes\\AutomationNotes\\sample1.txt");
		
		given()
		   .multiPart("files",fs1)
		   .multiPart("files",fs2)
		   .contentType("multipart/form-data")
		.when()
		   .post("http://localhost:8080/Multiple")
		.then();
	}
}
