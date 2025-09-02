package com.Testcases;
import com.base.*;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.base.BaseClass;
import com.pages.LoginPage;

public class Login_TestCases extends BaseClass{
	
	@BeforeMethod
	 void loginInint() {
		
		BaseClass.initialize(new LoginPage(driver));
	}
	
	@Test
	
	public void testLoginValidCredential() {
		
		LoginPage.username("dsa@gmail.com");
		LoginPage.password("kgb@123");
		LoginPage.Remember();
		LoginPage.btnlogin();
		Assert.assertEquals(LoginPage.txtAccount(), "Your Account");
	}

}
