package playwrightDemo;

import java.util.ArrayList;
import java.util.List;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Browser.NewPageOptions;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Locator.FilterOptions;
import com.microsoft.playwright.Page.ClickOptions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.BrowserChannel;
import com.microsoft.playwright.options.MouseButton;
import com.microsoft.playwright.options.SelectOption;
import com.microsoft.playwright.options.WaitUntilState;

public class Locators {

	static Playwright playwright = null;
	static Browser browser = null;
	static Page page = null;

	public static void main(String[] args) {

		tables();

		page.close();
		browser.close();
		playwright.close();
	}

	public static void locatorsTest() {
		playwright = Playwright.create();
		browser = playwright.firefox()
				.launch(new LaunchOptions().setHeadless(false).setSlowMo(50).setChannel("firefox"));
		page = browser.newPage();
		page.navigate("https://www.google.com/");

		page.locator("#ti6dpd").fill("puma messi");
		page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Search"));
	}

	public static void textBoxes() {
		playwright = Playwright.create();
		browser = playwright.firefox().launch(new LaunchOptions().setHeadless(false).setChannel("firefox"));
		page = browser.newPage();
		page.navigate("https://demoqa.com/text-box");
		Locator name = page.getByPlaceholder("Full Name");
		Locator email = page.getByPlaceholder("name@example.com");
		Locator currentAddress = page.getByPlaceholder("Current Address");
		Locator permanentAddress = page.locator("#permanentAddress");

		name.fill("puma messi");
		email.fill("mail@mail.com");
		currentAddress.fill("18, 2nd Cross Rd, Indiranagar, Bengaluru, Karnataka 560038, India");
		permanentAddress.fill("42, Bharathi Nagar Main Rd, Teynampet, Chennai, Tamil Nadu 600018, India");

		Locator button = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Submit"));
		button.click();

	}

	public static void checkBoxes() {
//		rc-tree-switcher rc-tree-switcher_close
		playwright = Playwright.create();
		browser = playwright.firefox()
				.launch(new LaunchOptions().setHeadless(false).setSlowMo(50).setChannel("firefox"));
		page = browser.newPage();
		page.navigate("https://demoqa.com/checkbox");
//		page.pause();

		Locator home = page.locator(".rc-tree-switcher.rc-tree-switcher_close");
		home.first().click();
		Locator desktop = page.getByLabel("Select Desktop");
		desktop.click();
		Locator documentPlusButton = page.locator(".rc-tree-switcher.rc-tree-switcher_close");
		documentPlusButton.nth(1).click();
//		page.pause();
		Locator workSpace = page.locator(".rc-tree-switcher.rc-tree-switcher_close");
		workSpace.nth(1).click();
		Locator selectReact = page.getByLabel("Select React");
		selectReact.click();
		Locator selectOffice = page.getByLabel("Select Office");
		selectOffice.click();
		Locator selectDownloads = page.getByLabel("Select Downloads");
		selectDownloads.click();

//		page.pause();
		Locator selectedItems = page.locator("//span[@class='text-success']");

		List<String> selectedItemsList = new ArrayList<String>();
		for (Locator temp : selectedItems.all()) {
			selectedItemsList.add(temp.textContent());
		}
		System.out.println(selectedItemsList.size());
		System.out.println(selectedItemsList);

	}

	public static void radioBoxes() {
		playwright = Playwright.create();
		browser = playwright.firefox().launch(new LaunchOptions().setHeadless(false).setChannel("firefox"));
		page = browser.newPage();
		page.navigate("https://demoqa.com/radio-button",
				new Page.NavigateOptions().setWaitUntil(WaitUntilState.DOMCONTENTLOADED));

		Locator yesBtnLocator = page.locator("#yesRadio");
		com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(yesBtnLocator).isVisible();
		yesBtnLocator.check();
		com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(yesBtnLocator).isChecked();

		Locator impressiveBtnLocator = page.locator("#impressiveRadio");
		com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(impressiveBtnLocator).isVisible();
		impressiveBtnLocator.check();
		com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(impressiveBtnLocator).isChecked();

		Locator noBtnLocator = page.locator("#noRadio");
		com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(noBtnLocator).isVisible();
		com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(noBtnLocator).isDisabled();

		page.pause();
	}

	public static void buttons() {
		playwright = Playwright.create();
		browser = playwright.firefox().launch(new LaunchOptions().setHeadless(false).setChannel("firefox"));
		page = browser.newPage();
		page.navigate("https://demoqa.com/buttons",
				new Page.NavigateOptions().setWaitUntil(WaitUntilState.DOMCONTENTLOADED));

		Locator dblClickBtn = page.getByText("Double Click Me");
		dblClickBtn.dblclick();

		Locator dblClickText = page.getByText("You have done a double click");
		com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(dblClickText).isVisible();

		Locator rightClickBtn = page.getByText("Right Click Me");
		rightClickBtn.click(new Locator.ClickOptions().setButton(MouseButton.RIGHT));

		Locator rightClickText = page.getByText("You have done a right click");
		com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(rightClickText).isVisible();

		Locator singleClickBtn = page.getByText("Click Me").nth(2);
		singleClickBtn.click();

		Locator singleClickBtnText = page.getByText("You have done a dynamic click");
		com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(singleClickBtnText).isVisible();

		page.pause();
	}

	public static void selectMenus() {
		playwright = Playwright.create();
		browser = playwright.firefox().launch(new LaunchOptions().setHeadless(false).setChannel("firefox"));
		page = browser.newPage(new NewPageOptions().setBaseURL("https://demoqa.com"));
		page.navigate("/select-menu", new Page.NavigateOptions().setWaitUntil(WaitUntilState.LOAD));

		Locator dropDownElement = page.locator("#withOptGroup");
		dropDownElement.click();
		Locator dropDown1 = page.getByText("Group 2, option 1", new Page.GetByTextOptions().setExact(true));
		dropDown1.click();

		com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(page.locator("#withOptGroup"))
				.containsText("Group 2, option 1");

		Locator dropDown2 = page.locator("//div[@class='css-hlgwow']").nth(1);
		dropDown2.click();
		page.getByText("Prof.", new Page.GetByTextOptions().setExact(true)).click();
		com.microsoft.playwright.assertions.PlaywrightAssertions
				.assertThat(page.locator("//div[@class='css-hlgwow']").nth(1)).containsText("Prof.");
		Locator selectOption = page.locator("#oldSelectMenu");
		selectOption.selectOption("Yellow");
		selectOption.selectOption(new SelectOption().setIndex(6));

		Locator multiSelectOption = page.locator("//div[@class='css-hlgwow']").nth(2);
		multiSelectOption.click();
		page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Green")).nth(1).click();
		com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(page.getByText("Green").nth(1))
				.isAttached();
		page.getByText("Blue").nth(1).click();
		com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(page.getByText("Blue").nth(1)).isAttached();
		page.getByText("Black").nth(1).click();
		com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(page.getByText("Black").nth(1))
				.isAttached();

		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Remove Green")).click();
		boolean elementCheck = page.getByText("Green").nth(1).isVisible() == false;
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Remove Blue")).click();
		elementCheck = page.getByText("Blue").nth(1).isVisible() == false;
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Remove Black")).click();
		elementCheck = page.getByText("Blue").nth(1).isVisible() == false;

		page.locator(".css-1wy0on6").nth(2).click();

		page.locator("#cars").selectOption(new String[] { "Volvo", "Audi" });

	}

	public static void tables() {
		playwright = Playwright.create();
		browser = playwright.firefox().launch(new LaunchOptions().setChannel("firefox").setHeadless(false));
		page = browser.newPage(new NewPageOptions().setBaseURL("https://letcode.in"));
		page.navigate("/table");

		int totalAmount = 0;
		Locator shoppingTablepriceList = page.locator("//table[@id='shopping']/tbody/tr/td[2]");
		for (Locator ele : shoppingTablepriceList.all()) {
			totalAmount += Integer.valueOf(ele.textContent());
		}

		Locator totalAmountelement = page.locator("//table[@id='shopping']/tfoot/tr/td[2]");

		com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(totalAmountelement)
				.containsText(String.valueOf(totalAmount));

		
		Locator attendanceTable=page.locator("#simpletable");
		Locator raj=attendanceTable.filter(new FilterOptions().setHasText("Raj"));
		raj.locator("#second").click();
		
		
		page.pause();
	}

}
