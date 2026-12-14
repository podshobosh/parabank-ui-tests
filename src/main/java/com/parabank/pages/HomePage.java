package com.parabank.pages;

import lombok.Getter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.parabank.utils.CommonUtils;
import com.parabank.utils.HoldOn;

public class HomePage {
    private final WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(this.driver, this);
    }

    @Getter
    @FindBy(name = "username")
    private WebElement usernameInputBox;

    @Getter
    @FindBy(name = "password")
    private WebElement passwordInputBox;

    @Getter
    @FindBy(xpath = "//input[@class='button']")
    private WebElement loginButton;

    @FindBy(xpath = "//a[text()='Forgot login info?']")
    private WebElement forgotLoginInfoLink;

    @Getter
    @FindBy(xpath = "//a[text()='Register']")
    private WebElement registerLink;

    public void login(String username, String password) {
        CommonUtils.type(driver, usernameInputBox, username);
        CommonUtils.type(driver, passwordInputBox, password);
        HoldOn.slowMo();
        loginButton.click();
    }

}
