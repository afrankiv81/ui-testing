package edu.depaul.ui.playwrightLLM;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * BookstoreLLMTest.java
 * This test was inspired by a large-language-model–generated approach.
 * It uses a slightly more concise and declarative style than the traditional one.
 */
public class BookstoreLLMTest {
    static Playwright playwright;
    static Browser browser;
    static Page page;

    @BeforeAll
    static void setup() {
        System.out.println("=== Starting LLM-based Bookstore Test Setup ===");
        playwright = Playwright.create();

        browser = playwright.chromium().launch(
            new BrowserType.LaunchOptions()
                .setChannel("msedge")
                .setHeadless(false)
                .setSlowMo(200)
        );

        page = browser.newPage();
        page.navigate("https://depaul.bncollege.com/");
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        System.out.println("✅ LLM version loaded the homepage.");
    }

    @Test
    void testSearchAndNavigate() {
        System.out.println("=== LLM-based search test ===");

        try {
            page.locator("input[placeholder*='Search'], input[id*='search']").first().fill("hoodie");
            page.keyboard().press("Enter");
            page.waitForLoadState(LoadState.NETWORKIDLE);
            System.out.println("✅ Search for hoodie submitted.");

            page.locator("a:has-text('DePaul')").first().click();
            page.waitForLoadState(LoadState.DOMCONTENTLOADED);
            System.out.println("✅ Opened product page.");

            String title = page.locator("h1").textContent();
            assertNotNull(title);
            System.out.println("🧾 Product title: " + title);
        } catch (Exception e) {
            fail("❌ LLM-based test failed: " + e.getMessage());
        }

        page.waitForTimeout(30000); // keep browser open for 30s
    }

    @AfterAll
    static void teardown() {
        System.out.println("=== LLM test finished ===");
        // browser.close(); playwright.close();
    }
}
