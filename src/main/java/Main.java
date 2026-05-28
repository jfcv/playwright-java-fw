import com.microsoft.playwright.*;

public class Main {
    public static void main(String[] args) {
        try(Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium().launch(
              new BrowserType.LaunchOptions().setHeadless(false)
            );

            BrowserContext context = browser.newContext();

            Page page = context.newPage();

            page.navigate("https://playwright.dev/java");

            System.out.println("Success ! Title:" + page.title());

            context.close();

            browser.close();
        }
    }
}
