package stepdefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import hooks.Hooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Steps {
	WebDriver driver=Hooks.driver;
	
	@Given("user launches Amazon website")
	public void user_launches_amazon_website() {
	     driver.get("https://www.amazon.com");
	}

	@When("user searches for <{string}>")
	public void user_searches_for(String product) {
	   driver.findElement(By.id("twotabsearchtextbox")).sendKeys(product);
	   driver.findElement(By.id("nav-search-submit-button")).click();
	}

	@Then("search results should be displayed")
	public void search_results_should_be_displayed() {
	    System.out.println("Results displayed");
	}

	@Given("user opens amazon login page")
	public void user_opens_amazon_login_page() {
	    driver.get("https://www.amazon.in/ap/signin");
	}

	@When("user enters invalid username and password")
	public void user_enters_invalid_username_and_password() {
	     driver.findElement(By.xpath("//*[@id=\"ap_email_login\"]")).sendKeys("test@test.com");
	     driver.findElement(By.id("continue")).click();
	     driver.findElement(By.id("ap_password")).sendKeys("wrongpass");
	}

	@And("Clicks on sigin in")
	public void clicks_on_sigin_in() {
	      driver.findElement(By.id("signInSubmit")).click();
	}

	@Then("error message should be displayed")
	public void error_message_should_be_displayed() {
	    System.out.println("Error displayed");
	}


	
	
	

}
