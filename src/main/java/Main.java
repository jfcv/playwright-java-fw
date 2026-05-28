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
        BoostrapFormPage formPage = new BoostrapFormPage(page);
        Page targetTab = context.waitForPage(() -> {
            page.evaluate("window.open('https://example.com', '_blank');");
        });

        String targetUrl = targetTab.url();

        formPage.navigateToPage("https://getbootstrap.com/docs/5.3/forms/overview/");
        formPage.fillForm("automation@test.com");

        assertThat(formPage.getEmailInput()).isVisible();
        assertThat(formPage.getCheckbox()).isChecked();
        assertThat(targetTab).hasTitle("Example Domain");

        context.tracing().stop(new Tracing.StopOptions()
                .setPath(Paths.get("trace.zip")));

        IO.println("pop-up window URL: " + targetUrl);

        targetTab.close();
        context.close();
        browser.close();

        com.microsoft.playwright.CLI.main(new String[]{"show-trace", "trace.zip"});
    } catch (IOException | InterruptedException e) {
        throw new RuntimeException(e);
    }
}
