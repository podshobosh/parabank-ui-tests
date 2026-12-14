package com.parabank.runners;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "classpath:features", glue = { "com.parabank.stepdefinitions",
                "com.parabank.hooks" }, plugin = {
                                "pretty",
                                "html:target/cucumber-reports.html",
                                "json:target/cucumber.json",
                                "junit:target/cucumber.xml",
                                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
                })
public class TestRunner extends AbstractTestNGCucumberTests {

        @Override
        @DataProvider(parallel = true)
        public Object[][] scenarios() {
                return super.scenarios();
        }
}
