import com.microsoft.playwright.*;
import pages.BoostrapFormPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

void main() {
    try (Playwright playwright = Playwright.create()) {

        Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );
        BrowserContext context = browser.newContext();

        context.tracing().start(new Tracing.StartOptions()
                .setScreenshots(true)
                .setSnapshots(true)
                .setSources(true));

        Page page = context.newPage();

        // intercept and block images before loading the page
        page.route("**/*.{png,jpg,jpeg,svg}", Route::abort);

        BoostrapFormPage formPage = new BoostrapFormPage(page);

        formPage.navigateToPage("https://getbootstrap.com/docs/5.3/forms/overview/");
        formPage.fillForm("automation@test.com");

        assertThat(formPage.getEmailInput()).isVisible();
        assertThat(formPage.getCheckbox()).isChecked();

        // saving the authentication state to a file
        context.storageState(new BrowserContext.StorageStateOptions()
                .setPath(Paths.get("auth_state.json")));
        System.out.println("Session state captured and save to auth_state.json");

        context.tracing().stop(new Tracing.StopOptions()
                .setPath(Paths.get("trace.zip")));

        IO.println("step 11: state persistence!");

        context.close();
        browser.close();

        com.microsoft.playwright.CLI.main(new String[]{"show-trace", "trace.zip"});
    } catch (IOException | InterruptedException e) {
        throw new RuntimeException(e);
    }
}
