package com.lamdatest.base;
import com.microsoft.playwright.*;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class BaseTest {

    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;

    // Read credentials from Environment Variables
    private final String LT_USERNAME = System.getenv("LT_USERNAME");
    private final String LT_ACCESS_KEY = System.getenv("LT_ACCESS_KEY");

    @Parameters({"browser", "platform" , "version"})
    @BeforeMethod(alwaysRun = true)
    public void setup(Method method,
                      @Optional("Chrome") String browserName,
                      @Optional("Windows 10") String platform,
                      @Optional("latest") String version) throws Exception {

        playwright = Playwright.create();

        String testName = method.getName();

        // Capabilities Map
        Map<String, Object> ltOptions = new HashMap<>();
        ltOptions.put("platform", platform);
        ltOptions.put("build", "Playwright TestMu Assignment");
        ltOptions.put("name", testName);
        ltOptions.put("user", LT_USERNAME);
        ltOptions.put("accessKey", LT_ACCESS_KEY);

        // Required logs
        ltOptions.put("video", true);
        ltOptions.put("network", true);
        ltOptions.put("console", true);
        ltOptions.put("visual", true);

        Map<String, Object> capabilities = new HashMap<>();
        capabilities.put("browserName", browserName);
        capabilities.put("browserVersion", version);
        capabilities.put("LT:Options", ltOptions);

        String capabilityJson = new com.google.gson.Gson().toJson(capabilities);

        String wsEndpoint = "wss://cdp.lambdatest.com/playwright?capabilities="
                + URLEncoder.encode(capabilityJson, StandardCharsets.UTF_8);

        browser = playwright.chromium().connect(wsEndpoint);

        context = browser.newContext();

        page = context.newPage();

        System.out.println("Running test on TestMu AI: " + testName);
    }

    @AfterMethod(alwaysRun = true)
    public void teardown(ITestResult result) {

        if (result.getStatus() == ITestResult.SUCCESS) {
            setTestStatus("passed", "Test passed");
        } else {
            setTestStatus("failed", "Test failed");
        }

        if (page != null)
            page.close();

        if (context != null)
            context.close();

        if (browser != null)
            browser.close();

        if (playwright != null)
            playwright.close();
    }

    private void setTestStatus(String status, String remark) {
        try {
            page.evaluate("_ => {}",
                    "lambdatest_action: {\"action\": \"setTestStatus\", \"arguments\": {\"status\": \""
                            + status + "\", \"remark\": \"" + remark + "\"}}");

        } catch (Exception e) {
            System.out.println("Unable to set status");
        }
    }
}