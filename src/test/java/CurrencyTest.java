import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.when;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

public class CurrencyTest {
    private final String BASE_URL = "https://kurs.onliner.by/sdapi/kurs/api/bestrate";

    @DataProvider(name = "currencies")
    public Object[][] currencyData() {
        return new Object[][]{
                {"RUB", 1, 100},
                {"USD", -1, 1},
                {"EUR", -1, 1},
        };
    }

    @Test(dataProvider = "currencies")
    public void checkCurrency(String currency, int expectedGrow, int expectedScale) {
        when()
                .get(BASE_URL + "?currency=" + currency + "&type=nbrb")
                .then()
                .log().all()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/rate_schema.json"))
                .header("Content-type", containsString("application/json"))
                .body("grow", equalTo(expectedGrow))
                .body("scale", equalTo(expectedScale));
    }
}
