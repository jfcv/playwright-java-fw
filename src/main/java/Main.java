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

            page.getByLabel("Email address").fill("automation@test.com");

            page.locator("#exampleCheck1").check();

            page.getByRole(AriaRole.BUTTON,
                    new Page.GetByRoleOptions().setName("Submit")).first().click();

            System.out.println("Actions executed smoothly!");

            context.close();
            browser.close();
        }
    }
}
