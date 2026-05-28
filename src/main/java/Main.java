import com.microsoft.playwright.*;
import pages.BoostrapFormPage;

import java.io.IOException;
import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Main {
    public static void main(String[] args) {
        try(Playwright playwright = Playwright.create()) {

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

            formPage.navigateToPage("https://getbootstrap.com/docs/5.3/forms/overview/");
            formPage.fillForm("automation@test.com");

            assertThat(formPage.getEmailInput()).isVisible();
            assertThat(formPage.getCheckbox()).isChecked();

            context.tracing().stop(new Tracing.StopOptions()
                    .setPath(Paths.get("trace.zip")));

            System.out.println("test ran! .. with the POM pattern");

            context.close();
            browser.close();

            com.microsoft.playwright.CLI.main(new String[]{"show-trace", "trace.zip"});
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
