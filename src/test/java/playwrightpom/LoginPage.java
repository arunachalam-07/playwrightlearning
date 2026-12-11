package playwrightpom;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class LoginPage {
	
	private final Locator username;
	private final Locator password;
	private final Locator submitButton;
	private final Page page;
	
	LoginPage(Page page)
	{
		this.page=page;
		username=this.page.locator("//input[@type='text' and @name='username']");
		password=this.page.locator("//input[@type='password' and @name='password']");
		submitButton=this.page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Log In"));
		
	}
	
	public  Locator usernameLocator()
	{
		return username;
	}
	
	public Locator passwordLocator()
	{
		return password;
	}
	
	public Locator submitBtn()
	{
		return submitButton;
	}

}
