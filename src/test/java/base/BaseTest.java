package base;


import com.microsoft.playwright.Page;
import hooks.Hooks;


public class BaseTest {
	 public static Page getPage() {
	        return Hooks.page;
	    }
}
