package com.bStack.Tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.bStack.Util.Utility;

@Listeners(com.bStack.TestListeners.ExtentITestNGListeners.class)

public class CheckoutPageTestCase extends BaseClass {
	
	String parentId;
  @BeforeClass
  public void getWindowDetails() {
	  parentId =driver.getWindowHandle();
	  System.out.println("Parent window handle is:" +parentId);
  }
  
  @Test(priority=1)
  public void placeOrder() {
	  int cartCount = cp.getAllCartItems();
	  System.out.println("Cart count before chechkout: "+cartCount);
	  
	  String actMsg = ct.checkOutProcess();
	  
	  Assert.assertTrue(actMsg.equals("Your Order has been successfully placed."),"TestCase Failed:No success message found");
	  System.out.println("TestCase Passed:Order placed");
	  
	  ct.orderDetails();
	  Utility.captureScreenshot(driver,"Receipt");
	  
  }
  
  @Test(priority=2)
  public void negavtiveCheckout() {
	  if(driver.getWindowHandle()==parentId) {
		  System.out.println("You have switched to parent window");
		  driver.switchTo().window(parentId);
		  ct.emptyBag(); 
	  }else {
		  System.out.println("You are already in the parent window");
		  ct.emptyBag();
	  }
  }
}
