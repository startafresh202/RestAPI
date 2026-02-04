package http.requests;

import static io.restassured.RestAssured.given;
import org.testng.annotations.Test;

public class GET_GetSingleObject {
	@Test(groups={"http requests","all"})
	public void test_GetSingleObject() {
		given()
			.pathParam("id", "ff8081819782e69e019c090a14411474")
		.when()
			.get("https://api.restful-api.dev/objects/{id}")
		.then()
			.statusCode(200);		
	}
}
