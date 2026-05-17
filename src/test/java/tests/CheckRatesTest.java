package tests;

import org.testng.annotations.Test;
import steps.RateStep;
import validstors.RateValidator;

public class CheckRatesTest {
    private final RateStep steps = new RateStep();
    private final RateValidator validator = new RateValidator();

    @Test
    public void checkRates(String currency) {
        String response = steps.getRatesResponse(currency);
        validator.validateSchema(currency);
        validator.validateHeaders(currency);
        validator.validateKeys("banks");
        validator.validateScaleRegex(response);
    }
}
