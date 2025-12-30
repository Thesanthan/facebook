package Stepdef;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;


public class FbStepdef {
	WebDriver driver;

    @Given("user launches the Facebook application")
    public void user_launches_the_facebook_application() {
    	WebDriverManager.chromedriver().setup();
    	driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(10, java.util.concurrent.TimeUnit.SECONDS);
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");
    }

    @When("user enters valid username and password")
    public void user_enters_valid_username_and_password() {
        driver.findElement(By.id("email"))
              .sendKeys("your_email_here");

        driver.findElement(By.id("pass"))
              .sendKeys("your_password_here");
    }

    @And("clicks on login button")
    public void clicks_on_login_button() {
        driver.findElement(By.name("login")).click();
    }

    @Then("user should be logged in successfully")
    public void user_should_be_logged_in_successfully() {
        System.out.println("Login attempted");
        driver.quit();
    }

}

    

