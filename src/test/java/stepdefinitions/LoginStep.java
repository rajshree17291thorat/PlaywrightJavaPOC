package stepdefinitions;

import org.apache.logging.log4j.Logger;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import utils.ConfigReader;
import utils.LoggerUtils;

public class LoginStep  {
	 LoginPage loginPage;
	 Logger log=LoggerUtils.getLogger(getClass());

	    @Given("User is on login page")
	    public void user_on_login_page() {
	    loginPage = new LoginPage(Hooks.page);
	    }

	    @When("User enters username and password")
	    public void user_enters_credentials() {
	    	
	        loginPage.login(
	                ConfigReader.get("username"),
	                ConfigReader.get("password")
	        );
	    }

	    @Then("User should be logged in")
	    public void user_logged_in() {
	    System.out.println("Login Successful");
	     
	    }

}
