package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.ecommerce.utilities.ElementUtils;
import org.apache.logging.log4j.Logger;
import com.ecommerce.utilities.LoggerUtils;

public class Bstack_LoginPage 
{
	private ElementUtils elementUtils;
	private static final Logger logger = LoggerUtils.getLogger(LoginPage.class);
	

    // Locators
    private By signInButton = By.id("signin");
    private By usernameDropdown = By.id("username");
    private By passwordDropdown = By.id("password");
    private By usernameOption = By.cssSelector("#react-select-2-option-0-0");
    private By passwordOption = By.cssSelector("#react-select-3-option-0-0");
    private By loginButton = By.id("login-btn");
    private By logoutButton = By.xpath("//span[@id='signin' and text()='Logout']");

    // Constructor
    public Bstack_LoginPage(WebDriver driver) 
    {
        elementUtils = new ElementUtils(driver);
    }

    // Click Sign In
    public void clickSignIn() {
    //    elementUtils.clickElement(signInButton);
        logger.info("Clicking Sign In button");

        elementUtils.clickElement(signInButton);

        logger.info("Sign In button clicked successfully");
    }

    // Select username
    public void selectUsername() {
    	   logger.info("Selecting username");
        elementUtils.clickElement(usernameDropdown);
        elementUtils.clickElement(usernameOption);
        logger.info("Username selection completed");
    }

    // Select password
    public void selectPassword() {
        elementUtils.clickElement(passwordDropdown);
        elementUtils.clickElement(passwordOption);
    }

    // Click Login
    public void clickLogin() {
        elementUtils.clickElement(loginButton);
    }

    // Complete login
    public void login() {
        clickSignIn();
        selectUsername();
        selectPassword();
        clickLogin();
    }
    
    
    // Verify successful login
    public boolean isLogoutDisplayed() {
        return elementUtils.isDisplayed(logoutButton);
    }
    
    
    // Complete login with multiple data
    public void logindata(String username, String password) 
    {
        clickSignIn();
        selectUsernamedata(username);
        selectPassworddata(password);
        clickLogin();
    }
    
    // Select username
    public void selectUsernamedata(String username) {
    	  By Optionuser = By.xpath("//div[contains(@id,'react-select-') and text()='"+username+"']");
    	 elementUtils.clickElement(usernameDropdown);
        elementUtils.clickElement(Optionuser);
    }

    // Select password
    public void selectPassworddata(String password) {
    	  By Optionpwd = By.xpath("//div[@id='react-select-3-option-0-0' and text()='"+password+"']");
    	elementUtils.clickElement(passwordDropdown);
        elementUtils.clickElement(Optionpwd);
    }
}
