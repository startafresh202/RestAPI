package authorizations;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

public class OAuth2 {

	@Test(groups={"authorizations","all"})
	public void testOAuth2() {
		String access_token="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&scope=&token_type=bearer";
		given()
			.auth().oauth2("gho_PapgNFdEwzZWGQ7axKDPZYWVaHSK4s18C")
		.when()
			.get("https://api.github.com/users")
		.then()
			.statusCode(200)
			.log().all();
	}
	
}
