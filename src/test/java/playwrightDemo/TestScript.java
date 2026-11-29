package playwrightDemo;

import java.nio.file.Paths;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Page.ScreenshotOptions;

public class TestScript {
	
	public static void main(String[] args) {
		
		Playwright playwright= Playwright.create();
		Browser browser=playwright.chromium().launch(new LaunchOptions().setHeadless(false).setChannel("chrome"));
		Page page=browser.newPage();
		page.navigate("https://playwright.dev/");
		page.screenshot(new ScreenshotOptions().setPath(Paths.get("example1.png")));
		page.close();
		browser.close();
		playwright.close();
	}

}
