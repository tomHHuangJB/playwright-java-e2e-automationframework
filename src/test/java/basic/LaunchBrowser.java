package basic;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LaunchBrowser {
    public static void main(String[] args) {
        Playwright playwright = Playwright.create();
        //webkit, firefox, chromium, use testNG parameter for cross browser test
        Browser browser = playwright.firefox().launch(
                new LaunchOptions().setHeadless(false)
        );
        Page page = browser.newPage();
        page.navigate("https://ecommerce-playground.lambdatest.io/");
        page.getByText("My account");
        // General CSS selector
        //page.locator("span.title");

        // CSS selector specifically matching the text content
        //page.locator("span.title:has-text('My account')");
        Locator myAccount = page.locator("//a[contains(., 'My account')][@role='button']");

        myAccount.hover();
        page.locator("//a[contains(.,'Login')]").click();
        assertThat(page).hasTitle("Account Login");
        page.getByPlaceholder("E-Mail Address").fill("hhhwyjob@gmail.com");

        page.getByPlaceholder("Password").fill("XX!uRiTfctmzz29");
        page.locator("//input[@value='Login']").click();
        assertThat(page).hasTitle("My Account");
        page.close();
        browser.close();
        playwright.close();
    }
}
