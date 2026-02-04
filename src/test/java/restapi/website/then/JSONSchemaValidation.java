package restapi.website.then;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;

public class JSONSchemaValidation {
	//@Test
	public void responseValidationWithThen() {
		given()	
		
		.when()
			.get("https://api.restful-api.dev/objects/7")
		.then();
			//.assertThat().body(JsonSchemaValidator.)
			
	}
}
