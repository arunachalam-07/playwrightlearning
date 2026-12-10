package playwrightDemo;

import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;

import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Browser.NewPageOptions;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Locator.FilterOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Page.GetByLabelOptions;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.Route;
import com.microsoft.playwright.Route.FulfillOptions;
import com.microsoft.playwright.APIRequest.NewContextOptions;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.MouseButton;
import com.microsoft.playwright.options.SelectOption;
import com.microsoft.playwright.options.WaitUntilState;

public class Locators {

	static Playwright playwright = null;
	static Browser browser = null;
	static Page page = null;

	public static void main(String[] args) {
		System.out.println("test started");
		networkMocking1();
		page.close();
		browser.close();
		playwright.close();
	}

	public static Browser browserSetup(Playwright playwright) {
		String os = System.getProperty("os.name").toLowerCase();
		LaunchOptions launchOptions = new LaunchOptions().setHeadless(true);

		System.out.println(os);
		if (os.contains("linux")) {
			launchOptions.setExecutablePath(Paths.get("/usr/bin/google-chrome"));
			return playwright.chromium().launch(launchOptions);
		}
		return playwright.chromium().launch(launchOptions);

	}

	public static void locatorsTest() {
		playwright = Playwright.create();
		browser = browserSetup(playwright);
		page = browser.newPage();
		page.navigate("https://www.google.com/");

		page.locator("#ti6dpd").fill("puma messi");
		page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Search"));
	}

	public static void textBoxes() {
		playwright = Playwright.create();
		browser = browserSetup(playwright);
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
		browser = browserSetup(playwright);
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
		browser = browserSetup(playwright);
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
		browser = browserSetup(playwright);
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
		browser = browserSetup(playwright);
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
		System.out.println("browser setup");
		browser = browserSetup(playwright);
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

		Locator attendanceTable = page.locator("#simpletable");
		Locator raj = attendanceTable.filter(new FilterOptions().setHasText("Raj"));
		raj.locator("#second").click();

		// sortable tables

		Locator sortableTable = page.locator("//table").nth(2);
		System.out.println("locator " + sortableTable);
		List<String> beforeSortlist = sortableTable.locator("tr td:nth-child(1)").allInnerTexts();
		Locator dessertSort = sortableTable.locator("//thead/tr/th").nth(0);
		dessertSort.click();
		List<String> afterSortlist = sortableTable.locator("tr td:nth-child(1)").allInnerTexts();
		Collections.sort(beforeSortlist);

		System.out.println(beforeSortlist);
		System.out.println(afterSortlist);
		Assert.assertEquals(beforeSortlist, afterSortlist);

	}

	public static void pagination() {
		playwright = Playwright.create();
		browser = playwright.chromium()
				.launch(new LaunchOptions().setChannel("chrome").setHeadless(false).setSlowMo(50));
		page = browser.newPage();
		page.navigate("https://datatables.net/examples/core/data_sources/dom.html",
				new Page.NavigateOptions().setWaitUntil(WaitUntilState.DOMCONTENTLOADED));
		String employeeName = "Serge Baldwin";
		Locator table = page.locator("//table[@id='example']");
		Locator nextButton = page.getByLabel("Next");
		boolean isFound = false;
		while (true) {
			Locator matchingElement = table.locator("tbody tr").filter(new FilterOptions().setHasText(employeeName));

			if (matchingElement.count() > 0) {
				System.out.println(matchingElement.locator("td").allInnerTexts());
				isFound = true;
				break;
			}

			if (nextButton.isDisabled()) {
				System.out.println("Reached last page record not found");
				break;
			}

			nextButton.click();

		}

	}

	public static void iFrames() {
		playwright = Playwright.create();
		browser = playwright.chromium().launch(new LaunchOptions().setChannel("chrome").setHeadless(false));
		page = browser.newPage(new NewPageOptions().setBaseURL("https://letcode.in"));
		page.route("**/*", route -> {
			String url = route.request().url();
			if (url.contains("googlesyndication") || url.contains("doubleclick") || url.contains("adservice")) {
				route.abort(); // Ad request-a network level-laye block pannidum!
			} else {
				route.resume(); // Normal site requests-a allow pannum
			}
		});
		page.navigate("/frame");

		FrameLocator frame = page.frameLocator("#firstFr");
//		page.pause();
		Locator fname = frame.getByPlaceholder("Enter name");
		fname.fill("puma");
		Locator lname = frame.getByPlaceholder("Enter email").nth(0);
		lname.fill("messi");

		Locator namePopup = frame.getByText("You have entered puma messi");
		com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(namePopup).isVisible();

		FrameLocator innerFrame = frame.frameLocator("//iframe[@title='Inner Frame']");
		Locator email = innerFrame.getByPlaceholder("Enter email").nth(0);
		email.fill("pumamessi@gmail.com");

	}

	public static void alerts() {
		playwright = Playwright.create();
		browser = playwright.chromium()
				.launch(new LaunchOptions().setChannel("chrome").setHeadless(false).setSlowMo(50));
		page = browser.newPage(new NewPageOptions().setBaseURL("http://letcode.in/"));
		page.navigate("/alert");

		page.onceDialog(dialog -> {
			System.out.println(dialog.message());

			dialog.accept();

		});

		Locator simpleAlert = page.getByText("Simple Alert");
		simpleAlert.click();

		page.onceDialog(dialog -> {

			System.out.println(dialog.message());
			dialog.dismiss();

		});

		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Confirm Alert")).click();

		page.onceDialog(dialog -> {
			System.out.println(dialog.message());
			dialog.accept("agree");
		});
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Prompt Alert")).click();

		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Modern Alert")).click();
		System.out
				.println((page.getByText("Modern Alert", new Page.GetByTextOptions().setExact(false)).allInnerTexts()));
		page.getByLabel("close").nth(0).click();

	}

	public static void windows() {
		playwright = Playwright.create();
		browser = playwright.chromium().launch(new LaunchOptions().setChannel("chrome").setHeadless(false));
		page = browser.newPage(new NewPageOptions().setBaseURL("https://letcode.in"));
		page.navigate("/window");

		Page childPage = page.waitForPopup(() -> {
			Locator homePage = page.getByText("Open Home Page");
			homePage.click();
		});

		childPage.waitForLoadState();
		childPage.close();

		// multi windows

		int initialCount = page.context().pages().size();

		Locator multipleWindows = page.getByRole(AriaRole.BUTTON,
				new Page.GetByRoleOptions().setName("Multiple Windows"));
		multipleWindows.click();

		page.context().waitForCondition(() -> page.context().pages().size() >= initialCount + 2);
		int finalCount = page.context().pages().size();
		System.out.println("current size " + finalCount + " " + "initial size" + initialCount);

		List<Page> pageList = page.context().pages();
		for (Page ele : pageList) {
			ele.waitForLoadState();
			System.out.println(ele.title() + " " + ele.url());
		}

		for (int i = 1; i < pageList.size(); i++) {
			pageList.get(i).close();
		}

	}

	public static void networkMocking() {
		playwright = Playwright.create();
		browser = playwright.chromium()
				.launch(new LaunchOptions().setChannel("chrome").setSlowMo(50).setHeadless(false));
		page = browser.newPage();

		page.route("**/api/v1/fruits", route -> {
			String fakeJson = "[{\"name\": \"Playwright Mango\", \"id\": 101}, {\"name\": \"Java Apple\", \"id\": 102}]";

			route.fulfill(new Route.FulfillOptions().setStatus(404));
//                    .setContentType("application/json")
//                    .setBody(fakeJson));

			// route.abort("failed");
		});

		Response response = page.waitForResponse("**/api/v1/fruits", () -> {
			page.navigate("https://demo.playwright.dev/api-mocking/");
		});
		System.out.println(response.status());

	}

	public static void networkMocking1() {
		String url = "https://jsonplaceholder.typicode.com";

		Playwright playwright = Playwright.create();

		browser = playwright.chromium()
				.launch(new LaunchOptions().setChannel("chrome").setSlowMo(50).setHeadless(true));
		page = browser.newPage(new NewPageOptions().setBaseURL(url));

		page.route("**/posts/**", route -> {

			APIResponse tempResponse = route.fetch();
			String tempResponseTxt = tempResponse.text();
			tempResponseTxt = tempResponseTxt.replace(
					"sunt aut facere repellat provident occaecati excepturi optio reprehenderit", "puma messi");

			route.fulfill(new Route.FulfillOptions().setResponse(tempResponse).setBody(tempResponseTxt));
		});

		Response getResponse1 = page.navigate("/posts/1");

		System.out.println(getResponse1.text() + " " + getResponse1.status());

		page.unroute("**/posts/**");
		page.route("**/posts/**", route -> {
			route.abort();

		});

		try
		{
		Response getResponse2 = page.navigate("/posts/2");
		System.out.println(getResponse2.text() + " " + getResponse2.status());
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		
		page.unroute("**/posts/**");
		page.route("**/posts/**", route->{
			HashMap<String,String> headerMaps=new HashMap<String, String>(route.request().headers());
			headerMaps.put("X-Audit-Source", "Playwright-QA");
		
			route.resume(new Route.ResumeOptions().setHeaders(headerMaps));
		});
		
		Response getResponse3 = page.navigate("/posts/3");
		System.out.println(getResponse3.headers().get("x-audit-source"));
		System.out.println(getResponse3.text() + " " + getResponse3.status());

	}

}
