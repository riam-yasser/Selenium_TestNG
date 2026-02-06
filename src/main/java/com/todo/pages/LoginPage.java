package com.todo.pages;

import java.io.IOException;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.todo.utils.BasePage;

public class LoginPage extends BasePage {
	/*
	 * Retrieve Element
	 * */
	
	@FindBy(css = ".ico-login") 
	public static WebElement loginBarMenu;
	
	@FindBy(xpath = "//input[@id='Email']") 
	public static WebElement emailField ;
	
	@FindBy(xpath = "//input[@id='Password']") 
	public static WebElement passwordField;
	
	@FindBy(css = "input[value='Log in']") 
	public static WebElement loginButton ;
	
	@FindBy(xpath = "//a[normalize-space()='ziedhannachi0@gmail.com']") 
	public static WebElement homePage;
	
	
	
	public LoginPage() throws IOException {
		PageFactory.initElements(driver, this);
		
	}
	
	/*
	 * Create Methods
	 * */
	public void loginScenario(String email, String password) {
		loginBarMenu.click();
		emailField.clear();
		emailField.sendKeys(email);
		passwordField.clear();
		passwordField.sendKeys(password);
		loginButton.click();
		
		}

	}
