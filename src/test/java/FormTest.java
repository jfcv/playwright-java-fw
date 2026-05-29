import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.BoostrapFormPage;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class FormTest extends BaseTest {
    private BoostrapFormPage formPage;

    @BeforeClass
    public void initializePOM() {
        // 'page' is safely inherited directly from BaseTest
        formPage = new BoostrapFormPage(page);
    }

    @Test
    public void testBootstrapFormSubmission() {
        formPage.navigateToPage("https://getbootstrap.com/docs/5.3/forms/overview/");
        formPage.fillForm("automation@test.com");

        assertThat(formPage.getEmailInput()).isVisible();
        assertThat(formPage.getCheckbox()).isChecked();
    }
}