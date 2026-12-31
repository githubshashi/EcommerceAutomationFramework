package com.ecommerce.driver;

import java.time.Duration;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import org.apache.logging.log4j.Logger;
import com.ecommerce.utilities.LoggerUtils;

import org.openqa.selenium.edge.EdgeDriver;

public class DriverFactory 
{

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    private static final Logger logger =LoggerUtils.getLogger(DriverFactory.class);

    // Initialize browser
    public static void initDriver(String browser) 
    {
        WebDriver webDriver;
        logger.info("Browser initialization started");
        logger.debug("Requested browser: {}", browser);

        // Keep your existing switch statement here.
        switch (browser.toLowerCase()) 
        {

            case "chrome":
                webDriver = new ChromeDriver();
                break;

            case "firefox":
                webDriver = new FirefoxDriver();
                break;

            case "edge":
                webDriver = new EdgeDriver();
                break;

            default:
                throw new IllegalArgumentException("Invalid browser: " + browser);
        }
        
        logger.info("{} browser launched successfully", browser);

        webDriver.manage().window().maximize();
        webDriver.manage().timeouts().implicitlyWait(Duration.ZERO);
        webDriver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

        driver.set(webDriver);
    }

    // Get browser instance
    public static WebDriver getDriver() 
    {

        if (driver.get() == null) {
        	 logger.error("WebDriver is not initialized");
            throw new IllegalStateException("Browser is not initialized");
        }
        return driver.get();
    }

    // Close browser
    public static void quitDriver() 
    {

        if (driver.get() != null) 
        {
        	  	logger.info("Closing browser");
        	    driver.get().quit();
        	    driver.remove();
        	    logger.info("Browser closed successfully");
        }
    }
}
