package com.todo.tests;

import static org.testng.Assert.assertEquals;

import java.io.IOException;
import org.testng.annotations.Test;
import com.todo.pages.LoginPage;
import com.todo.utils.Setup;

public class LoginTest extends Setup {
	public LoginTest() throws IOException {
		super();
		
	}
	
	LoginPage loginPage;
	
	@Test
	public void login() throws IOException {
		loginPage = new LoginPage();
		
		loginPage.loginScenario(prop.getProperty("email"),prop.getProperty("password"));
		assertEquals(
				LoginPage.homePage.getText(), prop.getProperty("email"));
				
	
	}

}
