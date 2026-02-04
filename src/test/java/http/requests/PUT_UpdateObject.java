package http.requests;
import static io.restassured.RestAssured.given;

import java.util.HashMap;
import java.util.LinkedHashMap;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class PUT_UpdateObject {
	@Test(groups={"http requests","all"})
	public void test_UpdateObject()
	{
		HashMap<String,String> nested=new LinkedHashMap<String,String>();
		nested.put("year", "2019");
		nested.put("price", "1849.99");
		nested.put("CPU model", "Intel Core i9");
		//nested.put("Hard disk size", "1 TB");
		nested.put("color", "silver");
		
		HashMap<String,Object> payload=new LinkedHashMap<String,Object>();	
		payload.put("name", "Apple MacBook Pro 16");
		payload.put("data",nested );
		
		given()
		.contentType(ContentType.JSON)
		.pathParam("id", "ff8081819782e69e019c095dc61a1712")			
		.body(payload)
			.log().all()
		.when()
			.put("https://api.restful-api.dev/objects/{id}")
		.then()
			.statusCode(200)
			.log().all();
	}
}
