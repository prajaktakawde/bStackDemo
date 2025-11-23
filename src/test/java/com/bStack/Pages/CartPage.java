package com.bStack.Pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
	
	//Encapsulation
	private WebDriver driver;
	
	//Initialize driver
	public CartPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	//Locators
	@FindBy(xpath ="/html[1]/body[1]/div[1]/div[1]/div[1]/main[1]/div[2]/div[3]/div[4]")WebElement iPhone11;
	@FindBy(xpath="/html[1]/body[1]/div[1]/div[1]/div[1]/main[1]/div[2]/div[8]/div[4]")WebElement iPhoneXS;
	@FindBy(xpath="/html[1]/body[1]/div[1]/div[1]/div[1]/main[1]/div[2]/div[9]/div[4]")WebElement iPhoneXR;
	@FindBy(xpath="/html[1]/body[1]/div[1]/div[1]/div[1]/main[1]/div[2]/div[11]/div[4]")WebElement GalaxyS20;
	
	//all addToCart items
	@FindBy(xpath="/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/span[1]")List<WebElement> cart;
	@FindBy(xpath="/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[2]/div[3]/div[2]/p[1]")WebElement bagPrice;

	//Method
	public void addToCart() {
		iPhone11.click();
	}
	
	public int addMultipleItems() {
		iPhone11.click();
		iPhoneXS.click();
		iPhoneXR.click();
		GalaxyS20.click();
		
		return cart.size();
	}
	
	public String cartAmount() {
		return bagPrice.getText();
	}
	
	public void removeItem(int max) {
		int count = 1;
		System.out.println("Total no of items in cart are:" +cart.size());
		
		for(WebElement i:cart)
		{
			i.click();
			count++;
			if(count>max) {
				break;
			}
		}
		System.out.println("Remaining items are:" +cart.size());
	}
	
	//cart items
	public int getAllCartItems() {
		return cart.size();
	}
}
