package com.parabank.hooks;

import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import io.qameta.allure.AttachmentOptions;

import java.io.ByteArrayInputStream;
import java.util.Base64;

import org.openqa.selenium.WebDriver;
import com.parabank.factory.DriverFactory;
import com.parabank.utils.ExtentReportManager;
import com.parabank.utils.Log;
import com.parabank.utils.ScreenshotUtils;

public class Hooks {

    @Before
    public void beforeScenario(Scenario scenario) {
        String scenarioName = scenario.getName();
        String tags = String.join(", ", scenario.getSourceTagNames());

        Log.info("====================== STARTING SCENARIO ======================");
        Log.info("Scenario: " + scenarioName);
        Log.info("Tags: " + tags);
        Log.info("===============================================================");

        ExtentReportManager.createTest(scenarioName);
    }

    @After
    public void afterScenario(Scenario scenario) {
        WebDriver driver = DriverFactory.peekDriver();

        if (scenario.isFailed()) {
            Log.error("Scenario failed: " + scenario.getName());

            if (driver != null) {
                try {
                    byte[] screenshot = ScreenshotUtils.takeScreenshotAsBytes(driver);

                    Allure.attachment("Screenshot on failure", "image/png",
                            new ByteArrayInputStream(screenshot), AttachmentOptions.withFileExtension(".png"));

                    ExtentReportManager.getTest().fail("Scenario failed: " + scenario.getName());
                    ExtentReportManager.attachScreenshot(
                            Base64.getEncoder().encodeToString(screenshot), "Screenshot on failure");
                } catch (Exception e) {
                    Log.error("Failed to capture screenshot for scenario: " + scenario.getName(), e);
                    ExtentReportManager.getTest().fail("Scenario failed, (screenshot capture failed)");
                }
            } else {
                Log.warn("No driver available, screenshot was not taken for scenario: " + scenario.getName());
                ExtentReportManager.getTest().fail("Scenario failed. (no Driver available)");
            }
        } else {
            ExtentReportManager.getTest().pass("Scenario passed: " + scenario.getName());
        }

        Log.info("====================== ENDING SCENARIO ======================");
        Log.info("Scenario Status: " + scenario.getStatus());
        Log.info("=============================================================");
    }

    @AfterAll
    public static void afterAll() { // static hooks
        ExtentReportManager.flush();
    }
}
