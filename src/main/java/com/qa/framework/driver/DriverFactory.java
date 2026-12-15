package com.qa.framework.driver;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.qa.framework.config.ConfigManager;

public class DriverFactory {

    private static final ThreadLocal<Browser> browser = new ThreadLocal<>();
    private static final ThreadLocal<Playwright> playwright = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> context = new ThreadLocal<>();
    private static final ThreadLocal<Page> page = new ThreadLocal<>();

    private DriverFactory() {
    }

    public static Page createPage() {
        String browserName = ConfigManager.getProperty("browser").toLowerCase().trim();
        boolean headless = ConfigManager.getBooleanProperty("headless");
        Playwright currentPlaywright = Playwright.create();
        playwright.set(currentPlaywright);
        Browser launchedBrowser;
        try { //Consider what happens if Chromium fails to launch. Your Playwright instance was created, but it hasn't yet been stored in the ThreadLocal.
            switch (browserName) {
                case "chromium":
                    launchedBrowser = currentPlaywright.chromium().launch(
                            new BrowserType.LaunchOptions().setHeadless(headless));
                    break;
                case "firefox":
                    launchedBrowser = currentPlaywright.firefox().launch(
                            new BrowserType.LaunchOptions().setHeadless(headless));
                    break;
                case "webkit":
                    launchedBrowser = currentPlaywright.webkit().launch(
                            new BrowserType.LaunchOptions().setHeadless(headless));
                    break;
                default:
                    throw new IllegalArgumentException("Unsupported browser: " + browserName);
            }

            browser.set(launchedBrowser);
            BrowserContext bContext = browser.get().newContext();
            Page newPage = bContext.newPage();
            context.set(bContext);
            page.set(newPage);
            return newPage;
        } catch (RuntimeException | Error e) {
            try {
                closeDriver();
            } catch (RuntimeException | Error cleanupException) {
                e.addSuppressed(cleanupException);
            }
            throw e;
        }
    }

    public static Browser getBrowser() {
        return browser.get();
    }


    public static Playwright getPlaywright() {
        return playwright.get();
    }


    public static BrowserContext getBrowserContext() {
        return context.get();
    }


    public static Page getPage() {
        return page.get();
    }


    public static void closeDriver() {

        try {
            if (context.get() != null) {
                context.get().close();
            }
        } finally {
            try {
                if (browser.get() != null) {
                    browser.get().close();
                }
            } finally {
                try {
                    if (playwright.get() != null) {
                        playwright.get().close();
                    }
                } finally {
                    page.remove();
                    context.remove();
                    browser.remove();
                    playwright.remove();
                }
            }
        }
    }
}
