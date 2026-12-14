package com.parabank.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import com.parabank.utils.AppUrls;
import com.parabank.utils.CommonUtils;
import com.parabank.utils.HoldOn;

public class AccountPage extends BasePage {

    public AccountPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//div[@id='rightPanel']/h1")
    private WebElement welcomeUserHeader;

    @FindBy(xpath = "//p[text()='Your account was created successfully. You are now logged in.']")
    private WebElement successMessage;

    @FindBy(xpath = "//h1[contains(.,'Accounts Overview')]")
    private WebElement accountOverviewText;

    @FindBy(xpath = "//h1[contains(.,'Open New Account')]")
    private WebElement openNewAccountMessage;

    @FindBy(id = "type")
    private WebElement accountTypeDropdown;

    @FindBy(id = "fromAccountId")
    private WebElement existingAccountDropdown;

    @FindBy(xpath = "//input[@value='Open New Account']")
    private WebElement openAccountButton;

    @FindBy(xpath = "//h1[text()='Account Opened!']")
    private WebElement accountOpenedMessage;

    @FindBy(xpath = "//p[contains(.,'Congratulations')]")
    private WebElement congratulationMessage;

    @FindBy(id = "newAccountId")
    private WebElement newAccountIdLink;

    public boolean isWelcomeUserVisible() {
        HoldOn.waitForElementToBeVisible(driver, welcomeUserHeader);
        return welcomeUserHeader.isDisplayed();
    }

    public boolean isAccountOverviewTextDisplayed() {
        HoldOn.waitForElementToBeVisible(driver, accountOverviewText);
        return accountOverviewText.isDisplayed();
    }

    public boolean isWelcomeMessageVisible() {
        HoldOn.waitForElementToBeVisible(driver, successMessage);
        return successMessage.isDisplayed();
    }

    public void goToNewAccount() {
        driver.get(AppUrls.BASE_URL + "/openaccount.htm");
        HoldOn.waitForElementToBeVisible(driver, openNewAccountMessage);
    }

    public void highlightMessage() {
        CommonUtils.highlight(driver, openNewAccountMessage);
    }

    public void selectCheckingAccount() {
        CommonUtils.highlight(driver, accountTypeDropdown);
        CommonUtils.selectFromDropdownWithText(accountTypeDropdown, "CHECKING");
    }

    public void selectDepositAccount() {
        CommonUtils.highlight(driver, existingAccountDropdown);
        CommonUtils.selectFromDropdownWithIndex(existingAccountDropdown, 0);
    }

    public void clickOpenAccountBttn() {
        openAccountButton.click();
    }

    public boolean isConfirmationMessageVisible() {
        HoldOn.waitForElementToBeVisible(driver, accountOpenedMessage);
        return accountOpenedMessage.isDisplayed();
    }

    public int getNewAccountId() {
        HoldOn.waitForElementToBeVisible(driver, newAccountIdLink);
        return Integer.parseInt(newAccountIdLink.getText().trim());
    }

    public boolean isOpenNewAccountMessageDisplayed() {
        HoldOn.waitForElementToBeVisible(driver, openNewAccountMessage);
        return openNewAccountMessage.isDisplayed();
    }

    public boolean isCongratulationMessageDisplayed() {
        HoldOn.waitForElementToBeVisible(driver, congratulationMessage);

        return congratulationMessage.isDisplayed();
    }
}
