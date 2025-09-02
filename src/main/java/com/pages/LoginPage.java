package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Page;

public class LoginPage implements Page {
	
	@FindBy(xpath="//*[@id=\"login-username\"]")  static WebElement  txtemail;
	@FindBy(id="login-password") static WebElement txtpassword;
	@FindBy(id="login-remember") static WebElement checkRemember;
	@FindBy(xpath = "//*[@id=\"login_form\"]/div[5]/div/button") static WebElement btnlogin;
	@FindBy(xpath = "//*[@id=\"main_content\"]/h2") static WebElement txtAccount;

	
	public LoginPage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}
	public static void username(String Email) {
		
		txtemail.sendKeys("email");
	}
	
	public static void password(String password) {
		
		txtpassword.sendKeys("password");
	}
	public static void Remember() {
		checkRemember.click();
	}
	
	public static  void btnlogin() {
		btnlogin.click();
	}
	public static  String txtAccount() {
		return txtAccount.getText();
	}
	
}
