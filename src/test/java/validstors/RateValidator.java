package validstors;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static javax.swing.UIManager.get;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasKey;
import static org.testng.AssertJUnit.assertTrue;

public class RateValidator {
    public void validateSchema(String url) {
        given()
                .when()
                .get(url)
                .then()
                .log().all()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/rate_schema.json"));
    }

    public void validateHeaders(String url){
        given()
                .when()
                .get(url)
                .then()
                .header("Content-type", containsString("application/json"));
    }

    public void validateKeys(String url){
        given()
                .when()
                .get(url)
                .then()
                .body("$",hasKey("bank"));
    }

    public void validateScaleRegex(String responseBody){
        String regex = "\"scale\":\\s*(?:[1-9]|[1-9]\\d{1,3}|10000)";
        String regexSc = "\"scale\":\\s*(?:[1-9]|[1-9]\\d{1,3}|10000)";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(responseBody);
        assertTrue(matcher.find());
    }

    }
