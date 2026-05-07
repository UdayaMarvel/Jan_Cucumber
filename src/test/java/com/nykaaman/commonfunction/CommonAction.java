package com.nykaaman.commonfunction;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CommonAction {
	public static WebDriver w;
	public static Actions a;
	public static Alert s;
	public static Select l;
	
	
	public void browserLaunch() {
		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("start-maximized");
		options.addArguments("disable-pop-up");
//		options.addArguments("--headless");
		w = new ChromeDriver(options);
	}
	public void dropdown(WebElement  e,String s) {
		l = new Select(e);
		l.selectByVisibleText(s);
	}
	public void dropdown(WebElement e, int i) {
		l.selectByIndex(i);
	}
	public void insertText(WebElement e, String name) {
		e.sendKeys(name);
	}
	public void press(WebElement e) {
		e.click();
	}
	
	public void mouseOver(WebElement e) {
		a = new Actions(w);
		a.moveToElement(e).build().perform();
	}
	public void mouseOver(WebElement e, int x, int y) {
		
		a.moveToElement(e, x, y).build();
	}
	
	public void insertText(WebElement e, String value,int i) {
		a.sendKeys(e, value).build().perform();
	}
	
	
	public void browserClose() {
		w.quit();
	}

}
