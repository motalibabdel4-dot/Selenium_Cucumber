package com.automation.e2eTests.page_objects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import com.automation.e2eTests.utils.BasePage;
import com.automation.e2eTests.utils.Setup;

public class HomePage extends BasePage{

	@FindBy(how = How.ID, using = "SoftTyp3")
	private static WebElement totalTikets;
	
	@FindBy(how = How.XPATH, using = "/html/body/div/div[2]/div/header/div/div[2]/div[2]")
	private static WebElement menuList;
	
	@FindBy(how = How.ID, using = "SoftTypography1-forwardRef")
	private static WebElement BtnDeconnecter;
	
	public HomePage() {
		super(Setup.getDriver());
	}
	
	public static WebElement getTotalTikets() {
		return totalTikets;
	}
	
	public static WebElement getMenuList() {
		return menuList;
	}
	
	public static WebElement getBtnDeconnecter() {
		return BtnDeconnecter;
	}
		

}
