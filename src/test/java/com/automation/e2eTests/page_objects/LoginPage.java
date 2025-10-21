package com.automation.e2eTests.page_objects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import com.automation.e2eTests.utils.BasePage;
import com.automation.e2eTests.utils.Setup;

public class LoginPage extends BasePage {

	/* Retrieve element */
	/*Login WebElement*/
	@FindBy(how = How.ID, using = "sign-in-email-input")
	private static WebElement username;

	@FindBy(how = How.ID, using = "sign-in-password-input")
	private static WebElement password;

	@FindBy(how = How.ID, using = "sign-in-button")
	private static WebElement btnLogin;
	
	/*Logout WebElement*/

	
	
	public LoginPage() {
		super(Setup.getDriver());
	}

	public static WebElement getUsername() {
		return username;
	}

	public static WebElement getPassword() {
		return password;
	}

	public static WebElement getBtnLogin() throws InterruptedException {
		return btnLogin;
	}

	
	
}
