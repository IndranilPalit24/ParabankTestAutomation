package DriverManager;

import ConfigManager.ConfigurationManager;
import com.microsoft.playwright.*;

public class PlaywrightManager {
    private static final ThreadLocal<Playwright> playwright = new ThreadLocal<>();
    private static final ThreadLocal<Browser> Browser = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> BrowserContext = new ThreadLocal<>();
    private static final ThreadLocal<Page> Page = new ThreadLocal<>();

    public static void initBrowser(String browser, boolean headless){
        if(playwright.get()==null){
            try{
                playwright.set(Playwright.create());
            }catch(RuntimeException e){
                playwright.remove();
                throw new IllegalStateException("Could not Start Playwright ", e);
            }
        }

        switch(browser.toLowerCase()) {
            case "chrome", "msedge":
                Browser.set(playwright.get()
                        .chromium()
                        .launch(new BrowserType.LaunchOptions()
                                .setHeadless(headless)
                                .setChannel(browser.toLowerCase())));
                break;

            case "firefox":
                Browser.set(playwright.get()
                        .firefox()
                        .launch(new BrowserType.LaunchOptions()
                                .setHeadless(headless)));
                break;

            case "safari":
                Browser.set(playwright.get()
                        .webkit()
                        .launch(new BrowserType.LaunchOptions()
                                .setHeadless(headless)));
                break;

            default:
                throw new IllegalArgumentException("Unknown Browser "+browser);
        }

        BrowserContext.set(Browser.get().newContext());
        Page.set(BrowserContext.get().newPage());
        //Upper limit for every auto-wait and locator wait, not a fixed delay
        Page.get().setDefaultTimeout(ConfigurationManager.getTimeout());
    }

    public static Page getPage(){
        return Page.get();
    }

    public static BrowserContext getContext(){
        return BrowserContext.get();
    }

    public static void closeBrowser(){
        if(Page.get()!=null){
            Page.get().close();
            Page.remove();
        }

        if(BrowserContext.get()!=null){
            BrowserContext.get().close();
            BrowserContext.remove();
        }

        if(Browser.get()!=null){
            Browser.get().close();
            Browser.remove();
        }

        if(playwright.get()!=null){
            playwright.get().close();
            playwright.remove();
        }
    }
}
