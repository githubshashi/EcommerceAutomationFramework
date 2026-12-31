package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.ecommerce.utilities.ElementUtils;

public class LoginPage 
{
	 private ElementUtils elementUtils;

	    // Constructor
	    public LoginPage(WebDriver driver) {
	        elementUtils = new ElementUtils(driver);
	    }

	    // Locators
	    private By searchBox = By.name("q");
	    private By searchButton = By.name("btnK");

	    // Page actions
	    public void searchGoogle(String searchText) {

	        elementUtils.enterText(searchBox, searchText);
	        elementUtils.keyboardActions_Enter(searchBox);
//	        elementUtils.clickElement(searchButton);
	    }
	}
