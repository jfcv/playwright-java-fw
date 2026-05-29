import com.microsoft.playwright.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import java.io.IOException;
import java.nio.file.Paths;

public class BaseTest {
    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;

    @BeforeClass
    public void setUp() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        context = browser.newContext();

        context.tracing().start(new Tracing.StartOptions()
                .setScreenshots(true)
                .setSnapshots(true)
                .setSources(true));

        page = context.newPage();

        // Optimize session: block images
        page.route("**/*.{png,jpg,jpeg,svg}", Route::abort);
    }

    @AfterClass
    public void tearDown() throws IOException, InterruptedException {
        context.storageState(new BrowserContext.StorageStateOptions().setPath(Paths.get("auth_state.json")));
        context.tracing().stop(new Tracing.StopOptions().setPath(Paths.get("trace.zip")));

        context.close();
        browser.close();
        playwright.close();

        System.out.println("Infrastructure tearDown complete. Opening trace...");
        com.microsoft.playwright.CLI.main(new String[]{"show-trace", "trace.zip"});
    }
}