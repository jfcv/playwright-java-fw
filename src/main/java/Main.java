import com.microsoft.playwright.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Main {
    public static void main(String[] args) {
        try(Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium().launch(
              new BrowserType.LaunchOptions().setHeadless(false)
            );

            BrowserContext context = browser.newContext();
            Page page = context.newPage();

            page.navigate("https://getbootstrap.com/docs/5.3/forms/overview/");

            // arrange
            Locator checkbox = page.locator("#exampleCheck1");

            // act
            page.getByLabel("Email address").fill("automation@test.com");
            checkbox.check();

            // assert
            assertThat(page).hasTitle("Forms · Bootstrap v5.3");
            assertThat(checkbox).isChecked();

            System.out.println("Assertions passed!");

            context.close();
            browser.close();
        }
    }
}
