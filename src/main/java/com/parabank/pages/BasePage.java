package com.parabank.pages;

import org.openqa.selenium.TimeoutException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import com.parabank.utils.HoldOn;

public abstract class BasePage {

    protected final WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    protected boolean isVisible(WebElement element) {
        try {
            HoldOn.waitForElementToBeVisible(driver, element);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

}
