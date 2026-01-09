package RegisterDefinitions;

import java.time.Duration;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AddToCartProduct {
	WebDriver driver;

	@Given("Launch browser")
	public void launch_browser() {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}

	@And("Navigate to url")
	public void navigate_to_url() {
		driver.get("https://automationexercise.com/");
	}

	@Then("Verify home page is visible successfully")
	public void verify_page_is_visible_successfully() {

		WebElement home = driver.findElement(By.xpath("//div[@id='slider-carousel']"));
		Assert.assertTrue("Home page is NOT visible!", home.isDisplayed());
	}

	@When("Click Products button")
	public void click_products_button() {
		driver.findElement(By.xpath("//a[contains(text(),'Products')]")).click();
	}

	@When("Hover over first product and click Add to cart")
	public void hover_over_first_product_and_click_add_to_cart() {

		// Scroll down (important)
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");

		Actions actions = new Actions(driver);

		// Hover over first product
		WebElement firstProduct = driver.findElement(By.xpath("(//div[@class='product-image-wrapper'])[1]"));
		actions.moveToElement(firstProduct).perform();

		// Locate Add to cart
		WebElement addToCartBtn = driver
				.findElement(By.xpath("(//div[@class='product-image-wrapper'])[1]//a[contains(text(),'Add to cart')]"));

		// JS click (most reliable)
		js.executeScript("arguments[0].click();", addToCartBtn);
	}

	@When("Click Continue Shopping button")
	public void click_continue_shopping_button() {
		driver.findElement(By.xpath("//button[contains(text(),'Continue Shopping')]")).click();
	}

	@When("Hover over second product and click Add to cart")
	public void hover_over_second_product_and_click_add_to_cart() {

		// Scroll down a little
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");

		Actions actions = new Actions(driver);

		// Hover over second product
		WebElement secondProduct = driver.findElement(By.xpath("(//div[@class='product-image-wrapper'])[2]"));
		actions.moveToElement(secondProduct).perform();

		// Click Add to cart (JS click for reliability)
		WebElement addToCartBtn = driver
				.findElement(By.xpath("(//div[@class='product-image-wrapper'])[2]//a[contains(text(),'Add to cart')]"));

		js.executeScript("arguments[0].click();", addToCartBtn);
	}

	@When("Click View Cart button")
	public void click_view_cart_button() {
		driver.findElement(By.xpath("//u[contains(text(),'View Cart')]")).click();
	}

	@Then("Verify both products are added to Cart")
	public void verify_both_products_are_added_to_cart() {
		
			List<WebElement> cartProducts =driver.findElements(By.xpath("//tr[contains(@id,'product-')]"));
			Assert.assertEquals("Both products are not added to cart", 2, cartProducts.size());
			
//			driver.findElement(By.xpath("//a[contains(text(),'Proceed To Checkout')]")).click();
			}

	@Then("Verify their prices, quantity and total price")
	public void verify_their_prices_quantity_and_total_price() {
		// Price of first product
	    String price1 = driver.findElement(
	            By.xpath("(//td[@class='cart_price']/p)[1]")
	    ).getText();

	    // Quantity of first product
	    String quantity1 = driver.findElement(
	            By.xpath("(//td[@class='cart_quantity']/button)[1]")
	    ).getText();

	    // Total price of first product
	    String total1 = driver.findElement(
	            By.xpath("(//td[@class='cart_total']/p)[1]")
	    ).getText();
	    
	 // Price of second product
	    String price2 = driver.findElement(
	            By.xpath("(//td[@class='cart_price']/p)[2]")
	    ).getText();

	    // Quantity of second product
	    String quantity2 = driver.findElement(
	            By.xpath("(//td[@class='cart_quantity']/button)[2]")
	    ).getText();

	    // Total price of second product
	    String total2 = driver.findElement(
	            By.xpath("(//td[@class='cart_total']/p)[2]")
	    ).getText();

	}
}
