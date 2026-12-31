package com.ecommerce.utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ElementUtils 
{

	 private WebDriver driver;
	    private WaitUtils waitUtils;

	    public ElementUtils(WebDriver driver) {
	        this.driver = driver;
	        this.waitUtils = new WaitUtils(driver);
	    }

	    // Click element
	    public void clickElement(By locator) 
	    {
	        waitUtils.waitForClickable(locator).click();
	    }

	    // Enter text
	    public void enterText(By locator, String text)
	    {
	        WebElement element = waitUtils.waitForVisibility(locator);
	        element.clear();
	        element.sendKeys(text);
	    }
	    
	    public void keyboardActions_Enter(By locator)
	    {
	        WebElement element = waitUtils.waitForVisibility(locator);
	        element.sendKeys(Keys.ENTER);
	    }

	    // Get element text
	    public String getText(By locator) {
	        return waitUtils.waitForVisibility(locator).getText();
	    }

	    // Check whether element is displayed
	    public boolean isDisplayed(By locator) {
	        try {
	            return waitUtils.waitForVisibility(locator).isDisplayed();
	        } catch (Exception e) {
	            return false;
	        }
	    }
}
