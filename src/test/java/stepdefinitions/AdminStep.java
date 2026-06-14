package stepdefinitions;
import org.apache.logging.log4j.Logger;

import hooks.Hooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.AdminPage;
import utils.ConfigReader;
import utils.LoggerUtils;

public class AdminStep {
	AdminPage adminPage;
	Logger log =LoggerUtils.getLogger(AdminStep.class);
	
	@When("User navigates to Admin page")
	public void user_navigates_to_admin_page() {
		adminPage = new AdminPage(Hooks.page);
		adminPage.navigateToAdmin();
	}

	@And("User clicks on Add button")
	public void user_clicks_on_add_button() {
		adminPage.clickAddButton();
	}

	@And("User enters user details")
	public void enter_user_details() {
		

		String password = ConfigReader.get("pass");
		log.info("password");
		System.out.println(password);
		String role = ConfigReader.get("role");
		String status = ConfigReader.get("status");
		String useradmin = ConfigReader.get("usernameadmin");
		String empName = ConfigReader.get("empName");	

		adminPage.addUser(role, empName, status, useradmin, password);
	}

	@Then("User should be added successfully")
	public void user_should_be_added_successfully() {
		//log
	//	System.out.println("User added successfully");
	}
}
