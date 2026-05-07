package com.nykaaman.objectRepository;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

import com.nykaaman.commonfunction.CommonAction;

public class Categories_Locators extends CommonAction {
	
	CommonAction co = new CommonAction();
	
	public Categories_Locators() {
		PageFactory.initElements(co.w, this);
	}
	@FindBy(xpath= "//a[contains(text(),'Gadgets')]")
	private WebElement gadgets;

	
	public WebElement getGadgets() {
		return gadgets;
	}
	
	@FindBy(xpath="//span[text()='Category']")
	private WebElement category;

	

	public WebElement getCategory() {
		return category;
	}
	
	@FindBy(xpath="(//span[text()='Cases & Covers'])[1]")
	private WebElement c_and_c;

	public WebElement getC_and_c() {
		return c_and_c;
	}

	
}
