package day_6;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.Arrays;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class SerializationAndDeserialization {

	// serialization
	
	@Test
	void Serialization() throws JsonProcessingException {
		StudentPojo stdpojo = new StudentPojo();
		stdpojo.setStudentId(01);
		stdpojo.setName("Deepak");
		stdpojo.setAddress("pune maharastra");
		String [] courses = {"java","python"};
		stdpojo.setCourses(courses);
		
		ObjectMapper objMapper = new ObjectMapper();
		String jsonData = objMapper.writerWithDefaultPrettyPrinter().writeValueAsString(stdpojo);
		System.out.println(jsonData);
	}
	
	//deserialization
	@Test
	void deserialization() throws JsonMappingException, JsonProcessingException {
		
		ObjectMapper objMapper = new ObjectMapper();
		String jsonData = "{\n" +
                "  \"studentId\": 101,\n" +
                "  \"name\": \"Deepak\",\n" +
                "  \"address\": \"Pune\",\n" +
                "  \"courses\": [\"Java\", \"Python\"]\n" +
                "}";
		StudentPojo student = objMapper.readValue(jsonData, StudentPojo.class);
		System.out.println("Student id is "+ student.getStudentId());
		System.out.println("Student name is "+ student.getName());
		System.out.println("Student address is "+ student.getAddress());
		System.out.println("Student courses is "+  Arrays.toString(student.getCourses()) );
	}
}
