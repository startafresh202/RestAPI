package http.requests;

import static io.restassured.RestAssured.given;
import org.testng.annotations.Test;

public class GET_ListOfAllObjects {
	@Test(groups={"http requests","all"})
	public void test_ListOfAllObjects() {
		given()
			
		.when()
			.get("https://api.restful-api.dev/objects")
		.then()
			.statusCode(200);	
	}

}

