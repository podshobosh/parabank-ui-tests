package com.parabank.stepdefinitions;

import com.parabank.context.TestContext;
import com.parabank.factory.DriverFactory;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import com.parabank.models.Customer;
import com.parabank.pages.AccountPage;
import com.parabank.pages.HomePage;
import com.parabank.pages.RegisterPage;
import com.parabank.utils.ConfigReader;
import com.parabank.utils.Log;
import com.parabank.utils.TestDataFactory;

import java.util.Map;

import org.testng.Assert;

public class AuthStepDefs {
    private final TestContext context;
    private final AccountPage accountPage;
    private final RegisterPage registerPage;
    private final HomePage homePage;

    public AuthStepDefs(TestContext context) {
        this.context = context;
        this.registerPage = new RegisterPage(DriverFactory.getDriver());
        this.accountPage = new AccountPage(DriverFactory.getDriver());
        this.homePage = new HomePage(DriverFactory.getDriver());
    }

    @Given("the customer is on the registration page")
    public void the_user_on_the_parabank_registration_page() {
        registerPage.openRegisterPage();
        Assert.assertTrue(registerPage.isOnRegistrationPage(), "Customer is not on the registration page");
    }

    @When("the customer registers with valid generated profile information")
    public void user_registers_with_generated_valid_customer_details() {
        Customer customer = TestDataFactory.validRetailBankingCustomer();
        context.setCustomer(customer);
        context.setUsername(customer.getUsername());
        context.setPassword(customer.getPassword());

        registerPage.register(customer);
        Log.info("Registered generated customer, username=" + customer.getUsername());
    }

    @When("user registers with the valid customer details")
    public void user_registers_with_the_valid_customer_details(Map<String, String> credentials) {
        String uniqueUsername = TestDataFactory.uniqueUsername();
        Customer customer = new Customer(
                credentials.get("firstName"),
                credentials.get("lastName"),
                credentials.get("address"),
                credentials.get("city"),
                credentials.get("state"),
                credentials.get("zip"),
                credentials.get("phone"),
                credentials.get("ssn"),
                uniqueUsername,
                credentials.get("password"));
        context.setCustomer(customer);
        context.setUsername(customer.getUsername());
        context.setPassword(customer.getPassword());
        registerPage.register(customer);

        Log.info("Registered customer from data table, username=" + customer.getUsername());
    }

    @Then("the customer registration should be successful")
    public void registration_should_succeed() {
        Assert.assertTrue(accountPage.isWelcomeMessageVisible(), "Welcome message is not visible");
        Assert.assertTrue(accountPage.isWelcomeUserVisible(), "Welcome User is not visible");
    }

    @When("the customer signs out")
    public void customer_logs_out() {
        DriverFactory.getDriver().get(ConfigReader.getProperty("base.ui.url") + "/logout.htm");
    }

    @When("the customer signs in with the newly registered credentials")
    public void customer_logs_in_with_the_newly_registered_credentials() {
        homePage.login(context.getUsername(), context.getPassword());
    }

    @When("customer logs in with registered credentials")
    public void customer_logs_in_with_registered_credentials() {
        homePage.login(ConfigReader.getProperty("test.user"), ConfigReader.getProperty("test.pass"));
        context.setCustomerId(Integer.parseInt(ConfigReader.getProperty("test.customer.id")));

        Log.info("Logged in as configured test user=" + ConfigReader.getProperty("test.user"));
    }

    @Then("account overview should be displayed")
    public void account_overview_should_be_displayed() {
        Assert.assertTrue(accountPage.isAccountOverviewTextDisplayed(), "Account Overview text is not displayed");
    }
}
