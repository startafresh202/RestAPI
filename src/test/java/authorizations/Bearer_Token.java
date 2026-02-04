package authorizations;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

public class Bearer_Token {
	@Test(groups={"authorizations","all"})
	public void testBearerToken() {
		given()
		.headers("Authorization","bearer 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")
			
		.when()
		.get("https://api.github.com/user/repos")
		
		.then()
		.statusCode(200)
		.log().all();		
	}
}
