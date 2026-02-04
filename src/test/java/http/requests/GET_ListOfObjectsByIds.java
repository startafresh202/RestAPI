package http.requests;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class GET_ListOfObjectsByIds {
	@Test(groups={"http requests","all"})
	public void test_ListOfObjectsByIds()
	{
		given()	
			.queryParam("id", "3","5","10")
		.when()
			.get("https://api.restful-api.dev/objects")
		.then()
			.statusCode(200)
			.log().all();
	}
}
