package com.parabank.hooks;

import com.parabank.factory.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import com.parabank.utils.ConfigReader;
import com.parabank.utils.HoldOn;
import com.parabank.utils.Log;
import com.parabank.utils.ScenarioContext;

public class BrowserHooks {
    private WebDriver driver;

    @Before()
    public void setUpBrowser() {
        Log.info("Initializing browser setup...");
        driver = DriverFactory.getDriver();
        driver.manage().deleteAllCookies();
        driver.manage().window().maximize();
        String baseUrl = ConfigReader.getProperty("home.page.url");
        Log.info("Navigating to: " + baseUrl);
        driver.get(baseUrl);
        HoldOn.waitForPageToLoad(driver);
        Log.info("Browser setup completed.");
    }

    @After()
    public void tearDownBrowser() {
        DriverFactory.quitDriver();
        ScenarioContext.clear();
    }
}
