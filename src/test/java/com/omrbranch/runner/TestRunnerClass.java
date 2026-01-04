package com.omrbranch.runner;

import org.junit.AfterClass;
import org.junit.runner.RunWith;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.report.Reporting;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.CucumberOptions.SnippetType;

@RunWith(Cucumber.class)
@CucumberOptions(tags = "@Login or @State or @City or @Adress", dryRun = false, monochrome = true, publish = false, stepNotifications = false, plugin = {
		"pretty",
		"json:target\\Output.json" }, snippets = SnippetType.CAMELCASE, features = "src\\test\\resources", glue = "com.omrbranch.stepdefination")
public class TestRunnerClass extends BaseClass {

	@AfterClass
	public static void afterClass() {
		Reporting.generateJVMReport("" + "\\target\\Output.json");

	}

}
