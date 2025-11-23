package com.bStack.Pages;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class LoginPage {
	
	//Encapsulation
	private WebDriver driver;
	
	//Initialize driver
	public LoginPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//Locators
	//Login Page
	@FindBy(id="signin")WebElement signIn;
	@FindBy(id="username")WebElement userName;
	@FindBy(xpath="//div[text()=demouser']")WebElement userValue;
	@FindBy(id="password")WebElement password;
	@FindBy(xpath="//div[text()='testingisfun99']")WebElement passwordValue;
	@FindBy(id="login-btn")WebElement loginBtn;
	
	
	//invalid credentials
	@FindBy(xpath="//div[@id=\"username\"]//div//div//div//div//input")WebElement inUname;
	@FindBy(xpath="//div[contains(@id,'react-select-')]")WebElement picUname;
	@FindBy(xpath="//div[@id='password']//div//div//div//div/inpiut")WebElement inPwd;
	@FindBy(xpath="//div[contains(@id,'react-select-')]")WebElement pickPwd;
	@FindBy(tagName="h3")WebElement invalidUserMsg;
	
	
	//all products
	@FindBy(className = "shelf-item__title")List<WebElement> allProducts;
	
	//sort products
	@FindBy(xpath="//div[@class='sort']//select")WebElement sort;
	
	//Methods
	
	//SignIn
	public void signIn() {
		signIn.click();
	}
	
	//Login with Valid Credentials
	public String validLogin() {
		userName.click();
		userValue.click();
		
		password.click();
		passwordValue.click();
		
		loginBtn.click();
		
		return driver.getCurrentUrl();
	}
	
	
	//login in invalid credentials
	public String invalidLogin() {
	inUname.sendKeys("Prajakta");
	picUname.click();
	inPwd.sendKeys("Prajakta123");
	pickPwd.click();
	loginBtn.click();
	
	String msg = invalidUserMsg.getText();
	return msg;
}
	
	//login with blank credentials
	public String blankLogin() {
	loginBtn.click();
	
	String msg = invalidUserMsg.getText();
	return msg;
	}
	
	
	//logout
	public void signOut() {
		signIn.click();
	}
	
	//get list of all products
	public int getAllProducts() {
		System.out.println("Total no of products are:" +allProducts.size());
		
		for(WebElement all : allProducts) {
			System.out.println(all.getText());
		}
		return allProducts.size();
	}
	
	//fetching filters and sorting products
	public void productSorting() {
		Select filter = new Select(sort);
		List<WebElement>  allOptions = filter.getOptions();
		
		//printing all the options
		for(WebElement a: allOptions) {
			System.out.println(a.getText());
		}
		
		//filtering as per available filters
		filter.selectByValue("lowestprice");
		filter.selectByValue("Highest to lowest");
	}
}