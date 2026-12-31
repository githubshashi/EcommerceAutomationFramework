package com.ecommerce.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.annotations.Test;

import com.ecommerce.BaseTest;
import com.ecommerce.driver.DriverFactory;
import com.ecommerce.pages.LoginPage;
import com.ecommerce.utilities.ConfigReader;
import com.ecommerce.utilities.ElementUtils;
import com.ecommerce.utilities.WaitUtils;

public class LoginTest extends BaseTest
{
	@Test
	public 	void verifyGoogleHomePage() throws InterruptedException
	{
		String Url=ConfigReader.getProperty("url");
		DriverFactory.getDriver().get(Url);
		System.out.println("Google homepage opened successfully");
		
		 ElementUtils elementUtils =new ElementUtils(DriverFactory.getDriver());
		
		WaitUtils wait = new WaitUtils(DriverFactory.getDriver());

//	        wait.waitForVisibility(By.xpath("//textarea[@name='q']")).sendKeys("Selenium Automation");
//	        Thread.sleep(2000);
//	        wait.waitForVisibility(By.xpath("//textarea[@name='q']")).sendKeys(Keys.ENTER);
		
		// ******** build reusable methods for interacting with web elements. with ElementUtils class
	        
//	        elementUtils.enterText(By.xpath("//textarea[@name='q']"), "Selenium Automation");
//	        Thread.sleep(2000);
//	        wait.waitForVisibility(By.xpath("//textarea[@name='q']")).sendKeys(Keys.ENTER);
	  
		//*******Using page objects which are defined in the ecommerce.pages package so by this Login test will no longer contains a By locator
	        LoginPage loginPage = new LoginPage(DriverFactory.getDriver());

	        loginPage.searchGoogle("Selenium Automation");

	         System.out.println("POM execution successful");
	     
	        System.out.println("Google search executed successfully");
	}
	
	
	
	

}
