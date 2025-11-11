package edu.depaul.ui.playwrightTraditional;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class BookstoreTest {
    static Playwright playwright;
    static Browser browser;
    static Page page;

    @BeforeAll
    static void setup() {
        System.out.println("=== Starting Bookstore Test Setup ===");

        // Create Playwright instance
        playwright = Playwright.create();

        // Launch Microsoft Edge (you can switch back to Chrome later)
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setChannel("msedge")    // ✅ Use Edge instead of Chrome
                        .setHeadless(false)      // Run visibly
                        .setSlowMo(250)          // Slow down actions for clarity
        );

        // Create a visible context + page
        BrowserContext context = browser.newContext(
                new Browser.NewContextOptions()
                        .setViewportSize(1400, 900)
        );
        page = context.newPage();

        // Navigate to bookstore
        System.out.println("🌐 Navigating to bookstore...");
        try {
            page.navigate("https://depaul.bncollege.com/");
            page.waitForLoadState(LoadState.DOMCONTENTLOADED);
            System.out.println("✅ Page loaded successfully.");
        } catch (Exception e) {
            System.out.println("❌ Failed to load bookstore page: " + e.getMessage());
        }
    }

    @Test
    void testPurchasePathway() {
        System.out.println("=== Starting Purchase Pathway Test ===");

        Locator searchBox = null;
        try {
            // Wait up to 60s for a search bar that may have dynamic attributes
            System.out.println("🕵️ Waiting for search bar...");
            page.waitForSelector(
                "input[placeholder='Search'], input[id='searchBar'], input[name='search'], input[aria-label='Search']",
                new Page.WaitForSelectorOptions().setTimeout(60000)
            );
            searchBox = page.locator(
                "input[placeholder='Search'], input[id='searchBar'], input[name='search'], input[aria-label='Search']"
            ).first();
            System.out.println("✅ Search bar found!");
        } catch (Exception e) {
            System.out.println("❌ Search bar not found after waiting. Printing HTML snippet for debugging...");
            String htmlSnippet = page.content();
            System.out.println(htmlSnippet.substring(0, Math.min(htmlSnippet.length(), 800)));
            fail("Search bar not found after waiting — page structure may have changed.");
        }

        // Interact with search bar
        try {
            searchBox.fill("earbuds");
            page.keyboard().press("Enter");
            page.waitForLoadState(LoadState.NETWORKIDLE);
            System.out.println("✅ Search submitted for 'earbuds'");
        } catch (Exception e) {
            fail("❌ Could not fill or submit search box: " + e.getMessage());
        }

        // Wait for product list
        page.waitForTimeout(4000);

        // Try to click JBL product
        try {
            page.locator("a:has-text('JBL')").first().click();
            page.waitForLoadState(LoadState.DOMCONTENTLOADED);
            System.out.println("🛍️ Opened JBL product page.");
        } catch (Exception e) {
            fail("❌ Could not click JBL product: " + e.getMessage());
        }

        // Verify product title
        try {
            String title = page.locator("h1").textContent();
            assertTrue(title.toLowerCase().contains("jbl"), "Product name should include 'JBL'");
            System.out.println("✅ Verified product title: " + title);
        } catch (Exception e) {
            fail("❌ Could not verify product title: " + e.getMessage());
        }

        // Add to cart
        try {
            page.locator("button:has-text('Add to Cart')").click();
            page.waitForTimeout(4000);
            System.out.println("🛒 Added product to cart.");
        } catch (Exception e) {
            fail("❌ Add to Cart button failed: " + e.getMessage());
        }

        // Open cart
        try {
            page.locator("a[aria-label='Cart']").click();
            page.waitForLoadState(LoadState.DOMCONTENTLOADED);
            assertTrue(page.locator("h1:has-text('Your Shopping Cart')").isVisible());
            System.out.println("✅ Cart page opened and verified.");
        } catch (Exception e) {
            fail("❌ Could not open cart: " + e.getMessage());
        }

        // Proceed to checkout
        try {
            page.locator("button:has-text('Proceed to Checkout')").click();
            page.waitForLoadState(LoadState.DOMCONTENTLOADED);
            boolean onCheckout = page.locator("text=Create Account").isVisible()
                    || page.locator("text=Proceed as Guest").isVisible();
            assertTrue(onCheckout, "Expected to reach checkout entry page.");
            System.out.println("✅ Checkout page reached successfully!");
        } catch (Exception e) {
            fail("❌ Checkout step failed: " + e.getMessage());
        }

        // Pause browser open for manual inspection
        System.out.println("🧭 Pausing for manual inspection (browser stays open for 60s)...");
        page.waitForTimeout(60000); // keeps browser open 1 minute
    }

    @AfterAll
    static void teardown() {
        System.out.println("=== Keeping Playwright browser open for manual inspection ===");
        // Commented out so the browser remains open after test
        // if (browser != null) browser.close();
        // if (playwright != null) playwright.close();
    }
}