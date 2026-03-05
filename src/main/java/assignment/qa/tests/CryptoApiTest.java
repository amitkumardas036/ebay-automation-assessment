package assignment.qa.tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSenderOptions;
import pojo.CryptoMarketData;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CryptoApiTest {




	    @Test
	    public void testBitcoinApi() throws Exception {

	        // 1️⃣ Send GET request
	        Response response = RestAssured
	                .given()
	                .baseUri("https://api.coingecko.com/api/v3")
	                .when()
	                .get("/coins/bitcoin")
	                .then()
	                .statusCode(200)
	                .extract()
	                .response();

	        // 2️⃣ Deserialize JSON to POJO
	        ObjectMapper mapper = new ObjectMapper();
	        CryptoMarketData crypto = mapper.readValue(response.asString(), CryptoMarketData.class);

	        // 2a️⃣ Verify BPI currencies USD, GBP, EUR exist
	        Map<String, Double> currentPrices = crypto.getMarket_data().getCurrent_price();
	        for (String currency : new String[]{"usd","gbp","eur"}) {
	            Assert.assertTrue(currentPrices.containsKey(currency), currency + " price missing");
	        }

	        // 2b️⃣ Verify market cap and total volume exist for USD, GBP, EUR
	        Map<String, Double> marketCap = crypto.getMarket_data().getMarket_cap();
	        Map<String, Double> totalVolume = crypto.getMarket_data().getTotal_volume();

	        for (String currency : new String[]{"usd","gbp","eur"}) {
	            Assert.assertTrue(marketCap.containsKey(currency), currency + " market cap missing");
	            Assert.assertTrue(totalVolume.containsKey(currency), currency + " total volume missing");
	        }

	        // 2c️⃣ Verify price change percentage over last 24h exists
	        Double priceChange24h = crypto.getMarket_data().getPrice_change_percentage_24h();
	        Assert.assertNotNull(priceChange24h, "Price change percentage 24h missing");

	        // 2d️⃣ Verify homepage URL is not empty
	        String[] homepage = crypto.getLinks().getHomepage();
	        Assert.assertNotNull(homepage, "Homepage array null");
	        Assert.assertTrue(homepage.length > 0, "Homepage array empty");
	        Assert.assertTrue(!homepage[0].isEmpty(), "Homepage URL empty");

	        System.out.println("All API validations passed successfully.");
	    }
	}
	
	

