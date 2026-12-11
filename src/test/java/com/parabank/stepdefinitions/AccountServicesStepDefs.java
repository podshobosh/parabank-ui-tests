package com.parabank.stepdefinitions;

import com.parabank.context.TestContext;
import com.parabank.factory.DriverFactory;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import com.parabank.pages.AccountPage;
import com.parabank.utils.Log;

public class AccountServicesStepDefs {

    private final TestContext context;
    private final AccountPage accountPage;

    public AccountServicesStepDefs(TestContext context) {

        this.context = context;
        this.accountPage = new AccountPage(DriverFactory.getDriver());
    }

    @When("the customer navigates to Open New Account")
    public void customer_clicks_on_open_new_account() {
        accountPage.goToNewAccount();
    }

    @Then("the Open New Account page should be displayed")
    public void customer_should_be_on_the_open_account_page() {
        accountPage.highlightMessage();
        Assert.assertTrue("Open New Account header is not displayed",
                accountPage.getOpenNewAccountMessage().isDisplayed());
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
        context.setNewAccountId(newAccountId);
        Log.info("Opened new checking account, accountId=" + newAccountId);
    }
}
