package day_5;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import java.util.List;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;

public class ParsingXMLResponse {

	// approch 1 for static data
//	@Test
	void testXMLResponse() {
		given()
		.when()
		   .get("https://www.floatrates.com/daily/usd.xml")
		.then()
		   .header("Content-Type","text/xml; charset=UTF-8")
		   .body("channel.item[0].baseName", equalTo("U.S. Dollar"))
		   ;
	}
	
	// approch 2 for dynamic data
	
	@Test
	void testXMLResponse2() {
		Response res =given()
		.when()
		   .get("https://www.floatrates.com/daily/usd.xml");
		
		XmlPath xmlObject = new XmlPath(res.asString());
		
		List<String> items = xmlObject.getList("channel.item");
		
		Assert.assertEquals(items.size(),146,"Not matched" );
		
		List<String> baseNames = xmlObject.getList("channel.item.baseName");
		
		boolean flag =false;
		for(String names :baseNames) {
			if(names.equals("U.S. Dollar")) flag=true;
			break;
			
		}
		Assert.assertEquals(flag, true,"names not present");
		
	}
	
	
	
	
}
