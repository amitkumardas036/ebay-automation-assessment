package assignment.qa.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class Assignment {

	@Test(description = "Validating the Add to cart functionality")
	public void validatecartStatus() {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		driver.get("https://www.ebay.com/");

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("gh-ac"))).sendKeys("Book");
		driver.findElement(By.xpath("//span[text()='Search']")).click();

		String parentTab = driver.getWindowHandle();

		wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("(//ul[contains(@class,'srp-results')]//a//span[contains(@class,'su-styled-tex')])[1]")))
				.click();
		;

		wait.until(ExpectedConditions.numberOfWindowsToBe(2));
		for (String tab : driver.getWindowHandles()) {
			if (!tab.equals(parentTab)) {
				driver.switchTo().window(tab);
				break;
			}
		}
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("atcBtn_btn_1"))).click();

		// wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("gh-cart-n")));

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//span[text()='See in cart'])[2]")))
				.click();

		// ==================== CART VERIFICATION USING ASSERT ====================
		String cartCount = driver.findElement(By.xpath("//span[text()='1']")).getText();
		Assert.assertEquals(cartCount, "1", "Cart count is incorrect!");
		System.out.println("Cart verification passed. Cart count: " + cartCount);

		// driver.findElement(By.xpath("//span[text()='Added to
		// cart']/ancestor::div[@class='lightbox-dialog__header']//button")).click();
		// System.out.println("Item added to cart successfully");

		driver.quit();
	}
}