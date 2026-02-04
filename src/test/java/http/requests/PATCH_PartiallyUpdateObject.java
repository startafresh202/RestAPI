package http.requests;

import static io.restassured.RestAssured.given;

import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class PATCH_PartiallyUpdateObject {
	@Test(groups={"http requests","all"})
	public void test_PartiallyUpdateObject() {
		JSONObject data=new JSONObject();
		JSONObject payload=new JSONObject();
		
		data.put("color", "silver");
		payload.put("name", "Apple MacBook Pro 16 (Updated Name)");
		payload.put("data", data);
		
		given()
		.pathParam("id", "ff8081819782e69e019c090a14411474")
			.contentType(ContentType.JSON)
			.body(payload.toString())
			.log().all()
		.when()
			.patch("https://api.restful-api.dev/objects/{id}")
		.then()
			.log().all();
		
	}

}
