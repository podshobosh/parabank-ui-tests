package com.parabank.stepdefinitions;

import com.parabank.context.TestContext;
import com.parabank.factory.DriverFactory;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import com.parabank.pages.HomePage;
import com.parabank.utils.ConfigReader;

import static org.junit.Assert.assertTrue;

public class SmokeSteps {

    private HomePage homePage;
    private final TestContext context;

    public SmokeSteps(TestContext context) {
        this.context = context;
        this.homePage = new HomePage(DriverFactory.getDriver());
    }

    @Given("user opens parabank homepage")
    public void user_opens_parabank_homepage() {
        DriverFactory.getDriver().get(ConfigReader.getProperty("home.page.url"));
    }

    @Then("the login panel is visible")
    public void the_login_panel_is_visible() {
        assertTrue(homePage.getUsernameInputBox().isDisplayed());
        assertTrue(homePage.getPasswordInputBox().isDisplayed());
        assertTrue(homePage.getLoginButton().isDisplayed());
    }
}
