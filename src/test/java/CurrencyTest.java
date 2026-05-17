import enums.Currency;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;
import static org.testng.AssertJUnit.assertTrue;

public class CurrencyTest {
    private final String BASE_URL = "https://kurs.onliner.by/sdapi/kurs/api/bestrate";

    @DataProvider(name = "currencies")
    public Object[][] currencyData() {
        return new Object[][]{
                {Currency.RUB.getCode()},
                {Currency.USD.getCode()},
                {Currency.EUR.getCode()},
        };
    }

    @Test(dataProvider = "currencies")
    public void checkCurrency(String currency, int expectedGrow, int expectedScale) {
        String url = BASE_URL + "?currency=" + currency + "&type=nbrb";
        String responseBody = given()
                .log().all()
                .when()
                .get(url)
                .then()
                .log().all()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/rate_schema.json"))
                .header("Content-type", containsString("application/json"))
                .body("$", hasKey("bank"))
                .body("grow", equalTo(expectedGrow))
                .body("scale", equalTo(expectedScale))
                .body("amount", equalTo("3,7889"))
                .extract()
                .asString();

        String regex = "\"scale\":\\s*(?:[1-9]|[1-9]\\d{1,3}|10000)";
        String regexSc = "\"scale\":\\s*(?:[1-9]|[1-9]\\d{1,3}|10000)";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(responseBody);
        assertTrue(matcher.find());

    }
}
