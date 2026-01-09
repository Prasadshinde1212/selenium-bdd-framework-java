package StepDefinitions;

import java.time.Duration; 

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

public class LoginSteps {

	WebDriver driver;

	@Given("^User is on Application Home Page$")
	public void user_application_home_page() {
		System.setProperty("webdriver.chrome.driver",
				System.getProperty("user.dir") + "\\driver\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.applitools.com/");
		
	}

	@Then("Application Page Title is")
	public void application_page_title_is() {

		String ActualTitle = driver.getTitle();
		String ExpectedTitle = "ACME Demo App by Applitools";
		Assert.assertEquals(ExpectedTitle, ActualTitle);
	}

	@Then("^User enters \"(.*)\" and \"(.*)\"$")
	public void user_enters_username_and_password(String uname, String Password) {
		driver.findElement(By.id("username")).sendKeys(uname);
		driver.findElement(By.id("password")).sendKeys(Password);
	}

	@Then("user clicks on Login Button")
	public void user_clicks_on_login_button() {
		driver.findElement(By.xpath("//a[text()='Sign in']")).click();
	}

	@When("User navigate to user Profile Page")
	public void user_navigate_to_user_profile_page() {
		String ActualTitle = driver.getTitle();
		String ExpectedTitle = "ACME demo app";
		Assert.assertEquals(ExpectedTitle,ActualTitle);
		 
		}
	@Then("Close the browser")
	public void close_the_browser() {
		driver.close();  
	}
}
