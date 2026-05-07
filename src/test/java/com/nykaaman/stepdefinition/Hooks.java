package com.nykaaman.stepdefinition;



import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.nykaaman.commonfunction.CommonAction;

import cucumber.api.Scenario;
import cucumber.api.java.After;
import cucumber.api.java.Before;



public class Hooks extends CommonAction{
	CommonAction co = new CommonAction();
	
	@Before
	public void startBrowser() {
		co.browserLaunch();
		
	}
	@After
	public void endBrowser(Scenario scenario) {
		final byte[] ss1 = ((TakesScreenshot)co.w).getScreenshotAs(OutputType.BYTES);
		scenario.embed(ss1, "image/png");
		co.browserClose();
		
	}

}
