package com.parabank.stepdefinitions;

import com.parabank.factory.DriverFactory;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import com.parabank.pages.AccountPage;
import com.parabank.utils.Log;
import com.parabank.utils.ScenarioContext;

public class AccountServicesStepDefs {
    private final WebDriver driver;
    private final AccountPage accountPage;

    public AccountServicesStepDefs() {
        this.driver = DriverFactory.getDriver();
        this.accountPage = new AccountPage();
    }

    @When("the customer navigates to Open New Account")
    public void customer_clicks_on_open_new_account() {
        accountPage.goToNewAccount();
        Log.info("Navigated to Open New Account page");
    }

    @Then("the Open New Account page should be displayed")
    public void customer_should_be_on_the_open_account_page() {
        accountPage.highlightMessage();
        Assert.assertTrue("Open New Account header is not displayed", accountPage.getOpenNewAccountMessage().isDisplayed());
    }

    @Then("the customer selects Checking as the account type")
    public void customer_customer_selects_checking_account_dropdown() {
        accountPage.selectCheckingAccount();
    }

    @Then("the customer selects an existing funding account")
    public void customer_selects_an_existing_account_to_fund_the_new_account() {
        accountPage.selectDepositAccount();
    }

    @When("the customer submits the open account request")
    public void customer_clicks_create_account_button() {
        accountPage.clickOpenAccountBttn();
    }

    @Then("the new checking account should be displayed in the UI")
    public void the_new_account_should_be_created_successfully() {
        Assert.assertTrue("Account Opened message is missing", accountPage.isConfirmationMessageVisible());
        Assert.assertTrue("Congratulations message is missing", accountPage.getCongratulationMessage().isDisplayed());
        int newAccountId = accountPage.getNewAccountId();
        ScenarioContext.put("newAccountId", newAccountId);
        Log.info("New checking account created with id=" + newAccountId);
    }
}
