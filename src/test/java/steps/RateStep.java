package steps;

import static io.restassured.RestAssured.given;

public class RateStep {
    private static final String BASE_URL = "https://kurs.onliner.by/sdapi/kurs/api/bestrate";

    public String getRatesResponse(String currency) {
        String url = BASE_URL + "?currency=" + currency + "&type=nbrb";
        return given()
                .log().all()
                .when()
                .get(url)
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .asString();

    }
}
