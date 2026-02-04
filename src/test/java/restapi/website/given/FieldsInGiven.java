package restapi.website.given;
import static io.restassured.RestAssured.given;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;

/*
Param - Query & Path
Auth
Headers
Body
*/

	public class FieldsInGiven {
		@Test(groups="all")
		public void test_FieldsInGiven(){
			given()
				.pathParam("id", "ff8081819782e69e019c0e11883d246c")
				.queryParam("page_number", "3")
				.auth().basic("username", "password")
				.header("Cache-Control","no-cache")
				.headers("Accept","*/*","Accept-Encoding","gzip, deflate, br")
				.cookie("cookie_name","cookie_value")
				//.body(payload)
				.contentType(ContentType.JSON)
				.log().all()
			.when()
				.put("https://api.restful-api.dev/objects/{id}")
			.then()
				.statusCode(200);
		}
	}