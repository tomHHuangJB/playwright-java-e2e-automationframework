package basic;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class InputFields {
    public static void main(String[] args) {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(
                    new LaunchOptions().setHeadless(false)
            );
            Page page = browser.newPage();
            page.navigate("https://www.lambdatest.com/selenium-playground/simple-form-demo");
            page.waitForLoadState(LoadState.DOMCONTENTLOADED);

            Locator messageInput = page.locator("input#user-message");
            messageInput.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
            assertThat(messageInput).isEditable();
            messageInput.click();
            messageInput.clear();
            messageInput.pressSequentially("Hey Tester", new Locator.PressSequentiallyOptions().setDelay(75));
            assertThat(messageInput).hasValue("Hey Tester");

            Locator getCheckedValueButton = page.locator("#showInput");
            getCheckedValueButton.click();
            assertThat(page.locator("#message")).hasText("Hey Tester");

            browser.close();
        }
    }
}
