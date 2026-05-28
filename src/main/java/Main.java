import com.microsoft.playwright.*;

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
            page.navigate("https://getbootstrap.com/docs/5.3/forms/overview/");

            // arrange
            Locator checkbox = page.locator("#exampleCheck1");

            // act
            page.getByLabel("Email address").fill("automation@test.com");
            checkbox.check();

            // assert
            assertThat(page).hasTitle("Forms · Bootstrap v5.3");
            assertThat(checkbox).isChecked();

            context.tracing().stop(new Tracing.StopOptions()
                    .setPath(Paths.get("trace.zip")));

            System.out.println("Trace file recorded!");

            context.close();
            browser.close();

            com.microsoft.playwright.CLI.main(new String[]{"show-trace", "trace.zip"});
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
