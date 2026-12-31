package com.ecommerce.tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import com.ecommerce.driver.DriverFactory;

public class DriverFactoryTest {

    @Test
    public void verifyBrowserLaunch() {

        DriverFactory.initDriver("chrome");

        DriverFactory.getDriver().get("https://www.google.com");

        System.out.println("Browser launched successfully");
    }

    @AfterMethod
    public void closeBrowser() {

        DriverFactory.quitDriver();
    }
}