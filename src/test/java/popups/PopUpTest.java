package popups;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class PopUpTest {
    private Playwright playwright;
    private Browser browser;
    private Page page;

    @BeforeAll
    void setup() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch();
        page = browser.newPage();
    }

    @AfterAll
    void teardown() {
        browser.close();
        playwright.close();
    }

    private String getPopupText() {
        page.waitForSelector(".ui-msg.ui-msg--normal");
        return page.locator(".ui-msg.ui-msg--normal").textContent();
    }

    @Test
    void testPopupMessages() {

        String initialText = getPopupText();
        assertTrue(initialText.contains("Your new time limit will start in 01-09-2025 00:00"));
        assertFalse(initialText.contains("Time limit updated!"));

        // לאחר המתנות - בכל פעם נקבל מחדש את הטקסט העדכני
        for (int i = 0; i < 3; i++) {
            page.waitForTimeout(360000);
            String updatedText = getPopupText();
            assertTrue(updatedText.contains("Your new time limit will start"));
        }

        String warningText = getPopupText();
        assertTrue(warningText.contains("If you amend your time limits with a pending request"));
        assertTrue(warningText.contains("Are you sure you want to continue?"));
    }
}
