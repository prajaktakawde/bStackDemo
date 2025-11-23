package com.bStack.Tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.bStack.TestListeners.ExtentITestNGListeners.class)
public class CartPageTestCase extends BaseClass{
  
	@BeforeClass
	
  public void login() {
		lp.validLogin();
  }
	
	@Test (priority=1)
	public void addOneProduct() {
		//add single product to the cart
		cp.addToCart();
	}
	
	@Test (priority=2)
	public void addMultipleProducts() throws InterruptedException {
		Thread.sleep(2000);
		
		//adding multiple products
		int bagCount = cp.addMultipleItems();
		
		Assert.assertEquals(bagCount,5);
		System.out.println("Test Passed, Total items in bag are: "+bagCount);
		
		String bagPrice = cp.cartAmount();
		Assert.assertTrue(bagPrice.contains("$2646.00"), "TestCase Failed:Amount not matched");
		System.out.println("TestCase Passed: Total amount is:"+bagPrice);
	}
	
	@Test (priority=3)
	public void removeFromCart() {
		//removing product from the cart
		cp.removeItem(2);
	}
	
}
