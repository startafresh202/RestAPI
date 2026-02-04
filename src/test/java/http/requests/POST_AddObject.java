package http.requests;

import static io.restassured.RestAssured.given;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.json.JSONObject;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;

//3 ways of creating payload
//with POJO
//with HashMap		
//with JSON Object

public class POST_AddObject {
	@Test(groups={"http requests","all"})
	public void test_AddObjectWithPOJO() {
//Nested JSON POJO	
		POJONested pn=new POJONested();
		pn.setYear("2019");
		pn.setPrice("1849.99");
		pn.setCpuModel("Intel Core i9");
		pn.setHardDiskSize("1 TB");
		
		POJO p=new POJO();
		p.setName("Apple MacBook Pro 16");
		p.setData(pn);
		
		given()
		.contentType(ContentType.JSON)			
		.body(p)
			.log().all()
		.when()
			.post("https://api.restful-api.dev/objects")
		.then()
			.statusCode(200)
			.log().all();		
	}
	
	@Test(groups={"http requests","all"})
	public void test_AddObjectWithHashMap() {
		HashMap<String,String> nested=new LinkedHashMap<String,String>();
		nested.put("year", "2019");
		nested.put("price", "1849.99");
		//nested.put("CPU model", "Intel Core i9");
		nested.put("Hard disk size", "1 TB");
		
		HashMap<String,Object> payload=new LinkedHashMap<String,Object>();	
		payload.put("name", "Apple MacBook Pro 16");
		payload.put("data",nested );
			
		given()
		.contentType(ContentType.JSON)			
		.body(payload)
			.log().all()
		.when()
			.post("https://api.restful-api.dev/objects")
		.then()
			.statusCode(200)
			.log().all();
	}
	
	@Test(groups={"http requests","all"})
	public void test_AddObjectWithJSONLibrary() {
		JSONObject payload=new JSONObject();
		JSONObject nested=new JSONObject();
		
		nested.put("year", "2019");
		nested.put("price", "1849.99");
		nested.put("CPU model", "Intel Core i9");
		nested.put("Hard disk size", "1 TB");
			
		payload.put("name", "Apple MacBook Pro 16");
		payload.put("data",nested );
				
		given()
		.contentType(ContentType.JSON)			
		.body(payload.toString())
			.log().all()
		.when()
			.post("https://api.restful-api.dev/objects")
		.then()
			.statusCode(200)
			.log().all();
	}	
}
