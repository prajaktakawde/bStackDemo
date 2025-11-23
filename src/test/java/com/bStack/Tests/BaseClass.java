package com.bStack.Tests;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.bStack.Pages.CartPage;
import com.bStack.Pages.CheckOutPage;
import com.bStack.Pages.LoginPage;

public class BaseClass {
  public static WebDriver driver;
  public static LoginPage lp;
  public static CartPage cp;
  public static CheckOutPage ct;
  
  @BeforeSuite
  public void launchApp() {
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  
	  driver.get("https://bstackdemo.com/");
	  
	  lp = new LoginPage(driver);
	  cp = new CartPage(driver);
	  ct = new CheckOutPage(driver);
	  }

  @AfterSuite
  public void closeApp() {
	  //driver.close
  }
  
}
