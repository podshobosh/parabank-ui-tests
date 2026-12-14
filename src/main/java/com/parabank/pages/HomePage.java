package com.parabank.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import com.parabank.utils.CommonUtils;
import com.parabank.utils.HoldOn;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(name = "username")
    private WebElement usernameInputBox;

    @FindBy(name = "password")
    private WebElement passwordInputBox;

    @FindBy(xpath = "//input[@class='button']")
    private WebElement loginButton;

    @FindBy(xpath = "//a[text()='Forgot login info?']")
    private WebElement forgotLoginInfoLink;

    @FindBy(xpath = "//a[text()='Register']")
    private WebElement registerLink;

    public void login(String username, String password) {
        CommonUtils.type(driver, usernameInputBox, username);
        CommonUtils.type(driver, passwordInputBox, password);
        HoldOn.slowMo();
        loginButton.click();
    }

    public boolean isLoginPanelDisplayed() {
        HoldOn.waitForElementToBeVisible(driver, usernameInputBox);
        HoldOn.waitForElementToBeVisible(driver, passwordInputBox);
        HoldOn.waitForElementToBeVisible(driver, loginButton);

        return usernameInputBox.isDisplayed()
                && passwordInputBox.isDisplayed()
                && loginButton.isDisplayed();

    }
}
