package playwrightpom;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;

public class Parabank {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Playwright playwright=Playwright.create();
		Browser browser=playwright.chromium().launch(new LaunchOptions().setChannel("chrome").setHeadless(false).setSlowMo(50));
		Page page=browser.newPage();
		page.navigate("https://parabank.parasoft.com/parabank/index.htm");
//		page.pause();
		LoginPage loginPage=new LoginPage(page);
		loginPage.usernameLocator().fill("john");
		loginPage.passwordLocator().fill("demo");
		loginPage.submitBtn().click();
		page.pause();

	}

}
