package com.Testcases;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.base.BaseClass;
import com.pages.RegisterPage;

public class Register_TestCases extends BaseClass {
	
	@BeforeMethod
	public void init(){
		
		BaseClass.initialize(new RegisterPage(driver));
		
		
	}
	
	@Test
	void testValidData() throws Exception {
		Thread.sleep(5000);
		RegisterPage.checkRegister("Developer","Ketan", "BHIDE", "dsa@gmail.com", "371654987", "989456123", "kgb@123", "kgb@123");
		Assert.assertEquals(rp.sucessText(), "Your email address has been added to our mailing list.");
}
/*
 * @Test void testEmailData() throws Exception { Thread.sleep(5000);
 * RegisterPage.checkRegister("Developer","NITISH", "BHIDE", "asd.com",
 * "321654987", "789456123", "Ngb@123", "Ngb@123");
 * Assert.assertEquals(rp.EmailErr(), "Wrong email please correct"); } }
 */


}