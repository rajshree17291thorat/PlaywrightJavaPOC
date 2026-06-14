package utils;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;

public class ActionUtils {
	private Page page;

	public ActionUtils(Page page) {
		this.page = page;
	}

	public void clickbutton(String locator) {
		page.locator(locator).click();
	}

	public void click(Locator element) {
		element.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
		element.click();
	}

	public void type(Locator element, String value) {
		element.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
		element.fill(value);
	}

	public void fill(String locator, String value) {
		page.locator(locator).fill(value);
	}

	public String getText(String locator) {
		return page.locator(locator).textContent();
	}

	public boolean isVisible(String locator) {
		return page.locator(locator).isVisible();
	}

	public void waitForElement(String locator) {
		page.locator(locator).waitFor();
	}

}
