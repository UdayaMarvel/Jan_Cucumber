package com.nykaaman.stepdefinition;

import java.awt.event.ActionEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import com.nykaaman.commonfunction.CommonAction;
import com.nykaaman.objectRepository.Categories_Locators;

import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import io.cucumber.datatable.DataTable;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Categories extends CommonAction{
	
	CommonAction co = new CommonAction();
	Categories_Locators lo = new Categories_Locators();
	
	@Given("launch the browser")
	public void launch_the_browser() {
//		 co.browserLaunch();
		System.out.println("run");
	}

	@When("pass the url {string}")
	public void pass_the_url(String url) throws IOException {
		File f = new File("C:\\Users\\ADMIN\\eclipse-workspace\\Jan_cucumber\\src\\test\\resources\\credentials.property");
		FileInputStream f1 = new FileInputStream(f);
	Properties p = new Properties();
	p.load(f1);
	String property = p.getProperty("URL");
	String user = p.getProperty("username");
	System.out.println(property);
	
	FileOutputStream f2 = new FileOutputStream(f);
	p.setProperty("email", "udayamarvel@gmail.com");
	p.store(f2, "email");
	   w.get(property);
	}

	@When("user search for a case one dim list")
	public void user_search_for_a_case_one_dim_list(DataTable dataTable) {
	    List<String> cases = dataTable.asList();
	   for (int i = 0; i < cases.size(); i++) {
		
	
	    String text = cases.get(i);
	  System.out.println(text);
	   }
	}
	
	@When("user search for a case one dim map")
	public void user_search_for_a_case_one_dim_map(DataTable dataTable) {
		Map<String, String> asMap = dataTable.asMap(String.class, String.class);
		String string = asMap.get("case2");
		System.out.println(string);
	}


	@Given("launch the nykaaman")
	public void launch_the_nykaaman() {
		System.out.println("nykaaman launched");
	  
	}

	@When("user clicks on gadgets")
	public void user_clicks_on_gadgets() throws InterruptedException {
		Thread.sleep(3000);
//	   WebElement gadgets = w.findElement(By.xpath("//a[contains(text(),'Gadgets')]"));
	   co.mouseOver(lo.getGadgets());
	   co.press(lo.getGadgets());
//	   co.mouseOver(gadgets);
//	   gadgets.click();
	   
	}

	@And("select the cases and covers in categories")
	public void select_the_cases_and_covers_in_categories() throws InterruptedException {
		Thread.sleep(3000);
//		WebElement categories = w.findElement(By.xpath("//span[text()='Category']"));
//		Actions a = new Actions(w);
//		a.moveToElement(lo.getCategory()).build().perform();
//		Thread.sleep(3000);
//		co.press(lo.getC_and_c());
		
	}

	@Then("validate the list of products")
	public void validate_the_list_of_products() {
		List<WebElement> findElements = w.findElements(By.xpath("//div[contains(@class,'productWrapper')]"));
		for (int i = 0; i < findElements.size(); i++) {
			WebElement webElement = findElements.get(i);
			String text = webElement.getText();
			System.out.println(text);
		}
	}
	

		@When("user search for a case {string}")
		public void user_search_for_a_case(String string) {
			WebElement e = w.findElement(By.name("search"));
			co.insertText(e, "asbe", 0);
		  System.out.println(string);
		}
		@Then("validate the list of products {string}")
		public void validate_the_list_of_products(String string) {
		  
		}

		@Then("executing dryRun")
		public void executing_dryRun() {
		    co.browserClose();
		}
}

//tagname[@an='av']
//tn[text()='txtvalue']
//tn[contains(@an,'partav')]
//tn[contains(text(),'parttxt')]

//tn[contains(text(),'parttext')]//following::tn






















