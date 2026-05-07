package com.nykaaman.stepdefinition;

import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(features=".\\src\\test\\resources",
				glue = "com.nykaaman.stepdefinition",
				tags = {"@sanity","@smoke"},
				plugin = {"html:target","json:target/reports.json"},
				dryRun = false,
				monochrome=true)
public class TestRunner {

}
