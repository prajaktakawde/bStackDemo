package com.bStack.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOutPage {
	
	//Encapsulation
	public WebDriver driver;
	
	//Initializing driver
	public CheckOutPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this );
	}
	
	//locators
	@FindBy(xpath = "/div[@class='buy-btn']")WebElement checkout;
	@FindBy(id ="firstNameInput")WebElement fname;
	@FindBy(id = "lastNameInput")WebElement lname;
	@FindBy(id ="addressLine1Input")WebElement address;
	@FindBy(id ="provinceInput")WebElement state;
	@FindBy(id ="postCodeInput")WebElement postalCode;
	@FindBy(id ="checkout-shipping-continue")WebElement submitBtn;
	@FindBy(className ="optimizedCheckout-buttonSecondary")WebElement continueBtn;
	@FindBy(id ="confirmation-message")WebElement confirmMsg;
	@FindBy(id="downloadpdf")WebElement reciept;
	@FindBy(xpath="//div[text()='Your order number is ']")WebElement orderMsg;
	@FindBy(tagName="strong")WebElement oderNo;
	
	//cart button
	@FindBy(className="bag--float-cart-closed")WebElement bag;
	
	//empty cart
	@FindBy(className="shelf-empty")WebElement emptyBag;
	@FindBy(xpath="//div[text()='Continue Shopping']")WebElement continueShopping;
	
	//methods
	public String checkOutProcess() {
		checkout.click();
		fname.sendKeys("Prajakta");
		lname.sendKeys("Kawde");
		address.sendKeys("Nagpur");
		state.sendKeys("Maharashtra");
		postalCode.sendKeys("441108");
		submitBtn.click();
		return confirmMsg.getText();
		
	}
	
	public void orderDetails() {
		System.out.println(orderMsg.getText());
		reciept.click();
	}
	
	public void emptyBag() {
		continueShopping.click();
		bag.click();
		
		if(emptyBag.getText().contains("Add some products in the bag")) {
			System.out.println("Add some products in the cart first!!!");
			continueShopping.click();
		}
	}
}
