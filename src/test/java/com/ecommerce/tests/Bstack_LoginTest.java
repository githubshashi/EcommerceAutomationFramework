package com.ecommerce.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.ecommerce.BaseTest;
import com.ecommerce.driver.DriverFactory;
import com.ecommerce.pages.Bstack_LoginPage;
import com.ecommerce.testdata.LoginDataProvider;
import com.ecommerce.utilities.ConfigReader;
import org.testng.annotations.Listeners;
import com.ecommerce.listeners.TestListener;

import org.apache.logging.log4j.Logger;
import com.ecommerce.utilities.LoggerUtils;

//@Listeners(TestListener.class)
public class Bstack_LoginTest extends BaseTest
{
	private static final Logger logger =LoggerUtils.getLogger(Bstack_LoginTest.class);
	 
	/* 	
	  @Test
	    public void verifySuccessfulLogin() {

	        // Open application
	        String url = ConfigReader.getProperty("url");
	        DriverFactory.getDriver().get(url);

	        // Verify page title
	        Assert.assertTrue(DriverFactory.getDriver().getTitle().contains("StackDemo"),"BStackDemo homepage did not load");

	        // Create page object
	        Bstack_LoginPage loginPage = new Bstack_LoginPage(DriverFactory.getDriver());

	        // Perform login
	        loginPage.login();

	        // Verify successful login
	        Assert.assertTrue(loginPage.isLogoutDisplayed(),"Login failed: Logout button is not displayed");

	        System.out.println("BStackDemo login successful!");
	        logger.info("Login successful for user:");
	        
	 logger.debug("This is a DEBUG message");

     logger.info("This is an INFO message");

     logger.warn("This is a WARN message");

     logger.error("This is an ERROR message");

     logger.fatal("This is a FATAL message");
	    }
	  
	*/ 
	@Test(dataProvider = "loginData", dataProviderClass = LoginDataProvider.class)
    public void verifyLogin(String username, String password) {
		
		  logger.info("Test started");

	          DriverFactory.getDriver().get(ConfigReader.getProperty("url"));

	          Bstack_LoginPage loginPage = new Bstack_LoginPage(DriverFactory.getDriver());

	          loginPage.logindata(username, password);

	          Assert.assertTrue(loginPage.isLogoutDisplayed(),"Login failed for user: " + username);

	       //   System.out.println("Login successful for user: " + username);
	          
	          logger.info("Login successful for user:"+ username);
	          
	          logger.debug("This is a DEBUG message");

	          logger.info("This is an INFO message");

	          logger.warn("This is a WARN message");

	          logger.error("This is an ERROR message");

	          logger.fatal("This is a FATAL message");
	      }

	
	@Test
	public void verifyApplicationTitle() {

	    DriverFactory.getDriver().get(ConfigReader.getProperty("url"));
	    String title = DriverFactory.getDriver().getTitle();
	    Assert.assertFalse(title.isEmpty(),"Application title should not be empty");
	}
	
/*

	  
	  
	  @Test(dataProvider = "loginDataExcel", dataProviderClass = LoginDataProvider.class)

	    public void verifyLogin(String username, String password, String execute) 
	  {
	        DriverFactory.getDriver().get(ConfigReader.getProperty("url"));
	        Bstack_LoginPage loginPage = new Bstack_LoginPage(DriverFactory.getDriver());

	        // LoginPage must select the matching username and password from the BStackDemo dropdowns.
	        loginPage.logindata(username, password);
	        Assert.assertTrue(loginPage.isLogoutDisplayed(),"Login failed for user: " + username);
	        System.out.println("Login successful for: " + username);
	    }
	    */
}
