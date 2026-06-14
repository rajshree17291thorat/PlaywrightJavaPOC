package pages;

import com.microsoft.playwright.Page;

import utils.ActionUtils;
import utils.Constants;
import utils.LoggerUtils;

public class LoginPage {

	Page page;
	org.apache.logging.log4j.Logger log;
	private ActionUtils actions;

    public LoginPage(Page page) {
        actions = new ActionUtils(page);
        log = LoggerUtils.getLogger(this.getClass());
    }


	public void login(String username, String password) {
		log.info("Entering username");
		actions.fill( Constants.USERNAME,username);
		//page.fill(Constants.USERNAME, username);
		log.info("Entering password");
		actions.fill( Constants.PASSWORD,password);
		//page.fill(Constants.PASSWORD, password);
		log.info("Clicking login button");
		//page.click(Constants.LOGIN_BTN);
		actions.clickbutton(Constants.LOGIN_BTN);
	}

}
