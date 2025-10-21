package com.automation.e2eTests.step_definitions;

import com.automation.e2eTests.page_objects.HomePage;
import com.automation.e2eTests.utils.SeleniumUtils;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomeStepDefinition {
	
	public HomePage homePage;
	public SeleniumUtils seleniumUtils;

	public HomeStepDefinition() {
		homePage = new HomePage();
		seleniumUtils = new SeleniumUtils();
	}
	

	@Then("Je me redirige vers la page Home {string}")
	public void jeMeRedirigeVersLaPageHome(String string) {

	}

	/*Logout*/
	@When("Je clique sur le menu en haut à gauche")
	public void jeCliqueSurLeMenuEnHautÀGauche() {

		seleniumUtils.clickOnElementUsingJs(HomePage.getMenuList());
		//seleniumUtils.click(HomePage.getMenuList());

	}
	
	@When("Je clique sur se deconnecter")
	public void jeCliqueSurSeDeconnecter() {

		seleniumUtils.click(HomePage.getBtnDeconnecter());	

	}

}
