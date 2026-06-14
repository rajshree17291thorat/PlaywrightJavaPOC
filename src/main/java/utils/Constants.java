package utils;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class Constants {



	// Login Page
	public static final String USERNAME = "input[name='username']";
	public static final String PASSWORD = "input[name='password']";
	public static final String LOGIN_BTN = "button[type='submit']";


	public static Locator ADMIN_TAB(Page page) {
		return page.getByRole(AriaRole.LINK,
	            new Page.GetByRoleOptions().setName("Admin"));
	}

	// Admin Page
	//public static final String ADMIN_TAB = "//span[text()='Admin']";

	public static Locator addButton(Page page) {
		return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Add"));
	}

	// userroledropdown options
	public static Locator userRoleDropdown(Page page) {
		return page.locator("//label[text()='User Role']/following::div[contains(@class,'select-text')][1]");
	}

	// Employee Name Input
	public static Locator employeeName(Page page) {
		return page.locator("input[placeholder='Type for hints...']");
	}

	// Employee Suggestion
	public static Locator employeeSuggestion(Page page) {
		return page.locator("//div[@role='listbox']//span").first();
	}

	// Status Dropdown
	public static Locator statusDropdown(Page page) {
		return page.locator("//label[text()='Status']/following::div[contains(@class,'select-text')][1]");
	}

	// Username Input
	public static Locator usernameadmin(Page page) {
		return page.locator("//label[text()='Username']/following::input[1]");
	}

	// Password Input
	public static Locator pass(Page page) {
		return page.locator("//label[text()='Password']/following::input[1]");
	}

	// Confirm Password Input
	public static Locator confirmPass(Page page) {
		return page.locator("//label[text()='Confirm Password']/following::input[1]");
	}

	// Save Button
	public static Locator saveButton(Page page) {
		return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save"));
	}

	// Search Username
	public static Locator searchUsername(Page page) {
		return page.locator("(//input[@class='oxd-input oxd-input--active'])[2]");
	}

	// Search Button
	public static Locator searchButton(Page page) {
		return page.locator("button:has-text('Search')");
	}

	// Dynamic Dropdown Option
	public static Locator dropdownOption(Page page, String option) {
		return page.locator("//div[@role='listbox']//span[text()='" + option + "']");
	}

	public static Locator addUserHeader(Page page) {
		return page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Add User"));
	}

	// cancel Button
	public static Locator cancelButton(Page page) {
		return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Cancel"));
	}

}
