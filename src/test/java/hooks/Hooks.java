package hooks;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.ConfigReader;
import utils.LoggerUtils;

public class Hooks {
	public static Playwright playwright;
	public static Browser browser;
	public static BrowserContext context;
	public static Page page;

	@Before
	public void setUp() {

		System.setProperty("PLAYWRIGHT_BROWSERS_PATH", "0");

		playwright = Playwright.create();

		browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

		context = browser.newContext(
				new Browser.NewContextOptions().setRecordVideoDir(Paths.get("videos/")).setRecordVideoSize(1280, 720));

		page = context.newPage();

		page.navigate(ConfigReader.get("url"));

		LoggerUtils.logger.info("Browser Launched");
	}

	@After
	public void tearDownScenario(Scenario scenario) {
		try {

			if (scenario.isFailed()) {

				byte[] screenshot = page.screenshot(new Page.ScreenshotOptions().setFullPage(true));
				String fileName = scenario.getName().replaceAll(" ", "_").replaceAll("[^a-zA-Z0-9_]", "") + "_"
						+ System.currentTimeMillis();
				;

				// Save locally
				// Path path = Paths.get(System.getProperty("user.dir"), "screenshots");
				// "src", "test", "resources", "screenshots", fileName + ".png");
				Path path = Paths.get(System.getProperty("user.dir"), "screenshots", fileName + ".png");

				Files.createDirectories(path.getParent());
				Files.write(path, screenshot);
				scenario.attach(screenshot, "image/png", fileName);

				System.out.println(" Screenshot saved: " + path.toString());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		context.close();
		browser.close();
		playwright.close();

		LoggerUtils.logger.info("END SCENARIO");
	}

}
