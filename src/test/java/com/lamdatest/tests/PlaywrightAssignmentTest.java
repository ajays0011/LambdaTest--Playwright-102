package com.lamdatest.tests;

import com.lamdatest.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PlaywrightAssignmentTest extends BaseTest {

    @Test
    public void testInputForm() {

        page.navigate("https://www.testmuai.com/selenium-playground/");
        page.setViewportSize(1920, 1080);

        page.click("text=Input Form Submit");

        // Click Submit without filling
        page.click("button:has-text('Submit')");

        // Fill form
        page.fill("input[name='name']", "Ajay");
        page.fill("input[placeholder='Email']", "ajay@test.com");
        page.fill("input[name='password']", "Password123");

        page.selectOption("select[name='country']", "United States");

        page.fill("input[name='company']", "Test Company");
        page.fill("input[name='city']", "Pune");
        page.fill("input[name='address_line1']", "Wakad");
        page.fill("input[name='address_line2']", "Pune");
        page.fill("input[placeholder='State']", "Maharashtra");
        page.fill("input[name='zip']", "411055");

        page.click("button:has-text('Submit')");

        // Validate success message
        String success =
                page.locator(".success-msg").textContent();

        Assert.assertTrue(success.contains(
                "Thanks for contacting us"));

        System.out.println("Scenario 3 Passed");
    }

    @Test
    public void testSimpleForm() {

        page.navigate("https://www.testmuai.com/selenium-playground/");
        page.setViewportSize(1920, 1080);

        // Click Simple Form Demo
        page.click("text=Simple Form Demo");

        // Validate URL
        Assert.assertTrue(page.url().contains("simple-form-demo"));

        // Create variable
        String message = "Welcome to TestMu AI";

        // Enter message
        page.fill("#user-message", message);

        // Click button
        page.click("#showInput");

        // Get displayed message
        String displayed =
                page.locator("#message").textContent();

        // Validate
        Assert.assertEquals(displayed, message);

        System.out.println("Scenario 1 Passed");
    }

    @Test
    public void testSlider() {

        page.navigate("https://www.testmuai.com/selenium-playground/");
        page.setViewportSize(1920, 1080);

        page.click("text=Drag & Drop Sliders");

        // Locate slider with default value 15
        var slider =
                page.locator("input[value='15']");

        // Drag slider to 95
        slider.fill("95");

        // Validate value
        String value =
                slider.inputValue();

        Assert.assertEquals(value, "95");

        System.out.println("Scenario 2 Passed");
    }
}