package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class BoostrapFormPage {
    private final Page page;

    private final Locator emailInput;
    private final Locator checkbox;

    public BoostrapFormPage(Page page) {
        this.page = page;
        this.emailInput = page.getByLabel("Email address");
        this.checkbox = page.locator("#exampleCheck1");
    }

    public void navigateToPage(String url) {
        page.navigate(url);
    }

    public void fillForm(String email) {
        emailInput.fill(email);
        checkbox.check();
    }

    public Locator getEmailInput() {
        return this.emailInput;
    }

    public Locator getCheckbox() {
        return this.checkbox;
    }
}
