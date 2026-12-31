package com.ecommerce;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.ecommerce.driver.DriverFactory;
import com.ecommerce.utilities.ConfigReader;

import org.apache.logging.log4j.Logger;
import com.ecommerce.utilities.LoggerUtils;

public class BaseTest 
{
	private static final Logger logger =LoggerUtils.getLogger(BaseTest.class);
	@BeforeMethod
	public void setup()
	{
	//	String browser=ConfigReader.getProperty("browser");
		 String browser = System.getProperty("browser","chrome");
		 logger.info("========== TEST SETUP STARTED ==========");

		    logger.info("Initializing browser");
	
		DriverFactory.initDriver(browser);
		  logger.info("Browser setup completed successfully");
	}
	
	@AfterMethod
	public void teardown()
	{
//		System.out.println("Closing browser");
//		DriverFactory.quitDriver();
		  logger.info("========== TEST TEARDOWN STARTED ==========");
		    DriverFactory.quitDriver();
		    logger.info("Test teardown completed");
	}
	
	

}
