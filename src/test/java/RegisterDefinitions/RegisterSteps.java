package RegisterDefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

public class RegisterSteps {
	WebDriver driver;
	
	@Given("User on Application Home Page")
	public void user_on_application_home_page() {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://automationexercise.com/");
	}
	@Then("Application Page Title is verify")
	public void application_page_title_is_verify() {
		String ActualTitle = driver.getTitle();
		String ExpectedTitle = "Automation Exercise";
		Assert.assertEquals(ExpectedTitle, ActualTitle);
	}
	@Then("User clicks on Signup \\/ Login & verify Title")
	public void user_clicks_on_signup_login_verify_title() {
		driver.findElement(By.xpath("//a[contains(text(),'Signup / Login')]")).click();
		String ActualTitle = driver.getTitle();
		String ExpectedTitle = "Automation Exercise - Signup / Login";
		Assert.assertEquals(ExpectedTitle, ActualTitle);
	}
	@Then("user enters Name & emails for sign up")
	public void user_enters_name_emails_for_sign_up() {
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Prasad");
		driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys("prasadshinde7249@gmail.com");
		driver.findElement(By.xpath("//button[text()='Signup']")).click();
	}
	@Then("user clicks on Signup Button & verify title")
	public void user_clicks_on_signup_button_verify_title() {
	    
	}
	@Then("user enter account information")
	public void user_enter_account_information() {
	    
	}
	@Then("clicks on  Create account button")
	public void clicks_on_create_account_button() {
	    
	}
	@When("User navigate to Signup Profile Page")
	public void user_navigate_to_signup_profile_page() {
	    
	}




}
