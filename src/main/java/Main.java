import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

public class Main {
    public static void main(String[] args) {
        try(Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium().launch(
              new BrowserType.LaunchOptions().setHeadless(false)
            );

            BrowserContext context = browser.newContext();

            Page page = context.newPage();

            page.navigate("https://getbootstrap.com/docs/5.3/forms/overview/");

            Locator emailField = page.getByLabel("Email address");

            Locator submitButton = page.getByRole(AriaRole.BUTTON,
                    new Page.GetByRoleOptions().setName("Submit")).first();

            System.out.println("Email field visible? " + emailField.isVisible());
            System.out.println("Submit button visible? " + submitButton.isVisible());

            context.close();
            browser.close();
        }
    }
}
