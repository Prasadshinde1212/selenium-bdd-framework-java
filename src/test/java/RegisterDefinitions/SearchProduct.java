package RegisterDefinitions;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.junit.Assert;

public class SearchProduct {

	WebDriver driver;

	@Given("User Launch browser")
	public void user_launch_browser() {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://automationexercise.com/");
	}

	@Then("Verify that home page is visible successfully")
	public void verify_that_home_page_is_visible_successfully() {
		String ActualTitle = driver.getTitle();
		String ExpectedTitle = "Automation Exercise";
		Assert.assertEquals(ExpectedTitle, ActualTitle);
	}

	@Then("Click on Products button")
	public void click_on_products_button() {
		driver.findElement(By.xpath("//a[contains(text(),'Products')]")).click();
	}

	@Then("Verify user is navigated to ALL PRODUCTS page successfully")
	public void verify_user_is_navigated_to_all_products_page_successfully() {
		String ActualTitle = driver.getTitle();
		String ExpectedTitle = "Automation Exercise - All Products";
		Assert.assertEquals(ExpectedTitle, ActualTitle);
	}

	@Then("Enter product name in search input and click search button")
	public void enter_product_name_in_search_input_and_click_search_button() {
		driver.findElement(By.id("search_product")).sendKeys("Winter Top");
		driver.findElement(By.xpath("//button[@id='submit_search']")).click();
	}

	@Then("Verify SEARCHED PRODUCTS is visible")
	public void verify_searched_products_is_visible() {
		
		WebElement element = driver.findElement(By.xpath("//h2[contains(text(),'Searched Products')]"));
		Assert.assertTrue(element.isDisplayed());
	}

	@Then("Verify all the products related to search are visible")
	public void verify_all_the_products_related_to_search_are_visible() {
			String SearchKeyword = "Winter Top";
			List<WebElement> ProductNames=driver.findElements(By.xpath("//div[@class='productinfo text-center']/p"));
			
			Assert.assertTrue("No Product Found!",ProductNames.size()>0);
			
			for(WebElement product :ProductNames) {
				Assert.assertTrue("product does not match search keyword",
						product.getText().toLowerCase().contains(SearchKeyword.toLowerCase()));
			}
			
			//optional
//			 // Assert list is not empty
//		    Assert.assertTrue("No products found!", products.size() > 0);
//
//		    // Verify each product is visible
//		    for (WebElement product : products) {
//		        Assert.assertTrue("A product is not visible!", product.isDisplayed());
//		    }
		}
	}

