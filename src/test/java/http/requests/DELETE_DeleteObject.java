package http.requests;

import static io.restassured.RestAssured.given;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class DELETE_DeleteObject {
	@Test(groups={"http requests","all"})
	public void test_DeleteObject() {
//Pre-requisite - Create id
		JSONObject payload=new JSONObject();
		JSONObject nested=new JSONObject();
		
		nested.put("year", "2019");
		nested.put("price", "1849.99");
		nested.put("CPU model", "Intel Core i9");
		nested.put("Hard disk size", "1 TB");
			
		payload.put("name", "Apple MacBook Pro 16");
		payload.put("data",nested );
				
		Response response=
		given()
			.contentType(ContentType.JSON)			
			.body(payload.toString())
		.when()
			.post("https://api.restful-api.dev/objects");
		String retrievedId = response.jsonPath().getString("id");
			
//Validate message in response
		response=
		given()
			.pathParam("id", retrievedId)
		.when()
			.delete("https://api.restful-api.dev/objects/{id}");
		String deleteMessage=response.jsonPath().getString("message");
		Assert.assertEquals(deleteMessage, "Object with id = "+retrievedId+" has been deleted.");
	}
}
