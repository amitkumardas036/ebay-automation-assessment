# Ebay Automation Assessment

This repository contains automation scripts developed as part of the automation assessment.

## Technologies Used

* Java
* Selenium WebDriver
* RestAssured
* TestNG
* Maven
* IntelliJ IDEA
* GitHub

---

## UI Automation Scenario

**Verify item can be added to cart on eBay**

Steps automated:

1. Open browser
2. Navigate to https://www.ebay.com
3. Search for **book**
4. Click the first item in search results
5. Click **Add to Cart**
6. Verify the cart item count is updated

---

## API Automation Scenario

API Endpoint:

https://api.coingecko.com/api/v3/coins/bitcoin

Validations performed:

* Send GET request
* Verify currencies:

  * USD
  * GBP
  * EUR
* Verify market cap exists
* Verify total volume exists
* Verify price change percentage (24h)
* Verify homepage URL is not empty

---

## How to Run the Tests

Run using TestNG:

Right click **testng.xml → Run**

or using Maven:

```
mvn clean test
```

---

## Author

Amit Kumar Das
