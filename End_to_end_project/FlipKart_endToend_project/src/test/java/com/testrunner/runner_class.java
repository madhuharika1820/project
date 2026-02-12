package com.testrunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
//import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/resources/Features",glue= {"com.stepdefinitions"},monochrome=true,
plugin= {"pretty","html:target/HtmlReports.html","json:target/JSONReports"})

public class runner_class extends AbstractTestNGCucumberTests{

}
