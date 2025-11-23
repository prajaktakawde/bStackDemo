package com.bStack.Tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

	@Listeners(com.bStack.TestListeners.ExtentITestNGListeners.class)

	public class LoginPageTestCase extends BaseClass {
	
	//when login credentials are valid
	@Test (priority=1)
	public void loginWithValidCredentials() {
		lp.signIn();
		String actUrl = lp.validLogin();
		Assert.assertTrue(actUrl.contains("signIn"),"Test Failed:Invalid Credentials");
		System.out.print("Test Case Passed: Valid Credentials");
	}
	
	//Listing all the products
	@Test (priority=2)
	public void getAllProductList() {
		int actTotalProd = lp.getAllProducts();
		
		Assert.assertEquals(actTotalProd, 25);
		System.out.println("TestCase Passed: Total products are 25");
	}
	
	//applying filters to sort the products
	@Test (priority=3)
	public void filters() {
		lp.productSorting();
		lp.signOut();
	}
	
	@Test (priority=4)
	public void loginWithInvalidCredentials() {
		lp.signIn();
		String msg =lp.invalidLogin();
		
		Assert.assertTrue(msg.contains("Invalid Username"),"Test Failed:Invalid Credentials");
		System.out.println("TestCase Passed:Error message is:" +msg);
	}
  
	//when login fields are blank
	@Test (priority=5)
	public void loginWithBlankCredentials() {
		driver.navigate().refresh();
		String actMsg = lp.blankLogin();
		Assert.assertTrue(actMsg.contains("Invalid Username"),"TestCase Failed:Invalid Credentials");
		System.out.println("Testcase Passed:Error message is:" +actMsg);
	}
}
