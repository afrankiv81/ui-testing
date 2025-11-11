package edu.depaul.ui.playwrightTraditional;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState; // ✅ Required for waitForLoadState
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class PlaywrightTest {
    static Playwright playwright;
    static Browser browser;
    static Page page;

    @BeforeAll
    static void setup() {
        System.out.println("=== Starting Playwright setup ===");

        playwright = Playwright.create();

        // Launch Chrome
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setChannel("chrome")     // use your installed Chrome
                        .setHeadless(false)       // show browser window
        );

        page = browser.newPage();

        // Navigate to DePaul Bookstore
        System.out.println("Navigating to https://depaul.bncollege.com/ ...");
        page.navigate("https://depaul.bncollege.com/");

        // ✅ Wait until DOM is loaded
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);

        System.out.println("Page loaded successfully!");
    }

    @Test
    void testTitle() {
        System.out.println("=== Running testTitle ===");
        String title = page.title();
        System.out.println("Page title: " + title);
        assertTrue(title.toLowerCase().contains("bookstore"),
                "Expected page title to contain 'bookstore'");
    }

    @AfterAll
    static void teardown() {
        System.out.println("=== Closing Playwright ===");
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }
}