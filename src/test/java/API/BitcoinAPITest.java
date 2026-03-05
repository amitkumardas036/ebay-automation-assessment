package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BitcoinAPITest {

    @Test
    public void verifyBitcoinAPI() {

        // Send GET Request
        Response response = RestAssured.get("https://api.coingecko.com/api/v3/coins/bitcoin");

        // Verify Status Code
        Assert.assertEquals(response.getStatusCode(), 200);

        // Verify currencies USD GBP EUR
        Float usd = response.jsonPath().getFloat("market_data.current_price.usd");
        Float gbp = response.jsonPath().getFloat("market_data.current_price.gbp");
        Float eur = response.jsonPath().getFloat("market_data.current_price.eur");

        Assert.assertNotNull(usd);
        Assert.assertNotNull(gbp);
        Assert.assertNotNull(eur);

        // Verify market cap
        Long marketCap = response.jsonPath().getLong("market_data.market_cap.usd");
        Assert.assertTrue(marketCap > 0);

        // Verify total volume
        Long volume = response.jsonPath().getLong("market_data.total_volume.usd");
        Assert.assertTrue(volume > 0);

        // Verify price change percentage
        Float priceChange = response.jsonPath().getFloat("market_data.price_change_percentage_24h");
        Assert.assertNotNull(priceChange);

        // Verify homepage URL
        String homepage = response.jsonPath().getString("links.homepage[0]");
        Assert.assertTrue(homepage != null && !homepage.isEmpty());

        System.out.println("All validations passed");
    }
}