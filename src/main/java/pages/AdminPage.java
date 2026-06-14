package pages;

import com.microsoft.playwright.Page;

import utils.ActionUtils;
import utils.Constants;
import utils.LoggerUtils;

public class AdminPage {

    private Page page;	
	org.apache.logging.log4j.Logger log;
	private ActionUtils actions;

	public AdminPage(Page page) {
		this.page=page;
	    actions =new ActionUtils(page);
		log = LoggerUtils.getLogger(this.getClass());
	}

	public void navigateToAdmin() {
		log.info("Navigate to admin page");		
		actions.click(Constants.ADMIN_TAB(page));   //Abtsraction  -hiding internal details (implemetation)
	}

	public void clickAddButton() {
		log.info("Clicking Add Button");
		actions.click(Constants.addButton(page));
		//Constants.addButton(page).click();
	}

	public void addUser(String role, String empName, String status, String username, String password) {
		log.info("Enter User details");
		if (password == null) {
			throw new RuntimeException("Password is NULL from config ");     //nulltimeexcpetion 
		}

		// User Role
		actions.click(Constants.userRoleDropdown(page));
		actions.click(Constants.dropdownOption(page,role));
		//Constants.userRoleDropdown(page).click();
		//Constants.dropdownOption(page, role).click();

		// Employee Name
		actions.type(Constants.employeeName(page),empName);
	//	Constants.employeeName(page).fill(empName);
		actions.click(Constants.employeeSuggestion(page));
		//Constants.employeeSuggestion(page).click();

		// Status
		actions.click(Constants.statusDropdown(page));
		actions.click(Constants.dropdownOption(page, status));
	//	Constants.statusDropdown(page).click();
	//	Constants.dropdownOption(page, status).click();

		// Username
		actions.type(Constants.usernameadmin(page),username);
	//	Constants.usernameadmin(page).fill(username);

		// Password
		actions.type(Constants.pass(page), password);
	//	Constants.pass(page).fill(password);
		actions.type(Constants.confirmPass(page), password);
	//	Constants.confirmPass(page).fill(password);

		// Save
		actions.click(Constants.saveButton(page));
	//	Constants.saveButton(page).click();
	}

	public boolean isUserAdded() {
		log.info("User Added Succesfully");
	//	actions.isVisible(null)
		return page.getByText("Success").isVisible();
	}
}
