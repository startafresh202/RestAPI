package restapi.website.then;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;

import java.util.concurrent.TimeUnit;

public class GETParseResponse {
	@Test(groups="all")
	public void responseValidationWithResponseObject() {
		Response res=
			given()	
				.queryParam("id", "3","5","10")
			.when()
				.get("https://api.restful-api.dev/objects");	
//With TestNG assertions	
		Assert.assertEquals(res.statusCode(), 200);
		Assert.assertEquals(res.getContentType(), "application/json");
		Assert.assertEquals(res.getHeader("Connection"), "keep-alive");
//Capture response data from body
		String capacity=res.jsonPath().get("[2].data.Capacity").toString();
		Assert.assertEquals(capacity, "64 GB");
	}	

	@Test(groups="all")
	public void responseValidationWithThen() {
		given()	
			.queryParam("id", "3","5","10")
		.when()
			.get("https://api.restful-api.dev/objects")
		.then()
			.statusCode(200)
			.body("[2].data.Capacity",equalTo("64 GB"))
			.log().all();
	}
}
