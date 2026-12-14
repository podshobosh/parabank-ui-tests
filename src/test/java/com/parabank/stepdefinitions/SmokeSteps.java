package com.parabank.stepdefinitions;

import com.parabank.factory.DriverFactory;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import com.parabank.pages.HomePage;
import com.parabank.utils.ConfigReader;

import org.testng.Assert;

public class SmokeSteps {

    private HomePage homePage;

    public SmokeSteps() {
        this.homePage = new HomePage(DriverFactory.getDriver());
    }

    @Given("user opens parabank homepage")
    public void user_opens_parabank_homepage() {
        DriverFactory.getDriver().get(ConfigReader.getProperty("home.page.url"));
    }

    @Then("the login panel is visible")
    public void the_login_panel_is_visible() {
        Assert.assertTrue(homePage.isLoginPanelDisplayed(), "Login panel should be displayed on the home page");
    }
}
