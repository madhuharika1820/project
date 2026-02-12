package com.stepdefinitions;

import java.io.IOException;

import com.Baseclass.Library;
import com.pages.SearchPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SearchMobile_Testcase extends Library{
	SearchPage sp;
	
	@Given("launch the flipkart application")
	public void launch_the_flipkart_application() throws IOException {
		//driver.navigate().to("//www.flipkart.com/");
		launchapplication();
		sp =new SearchPage(driver);
		
	}

	@When("close the popup")
	public void close_the_popup() {
		//System.out.println(driver.getTitle());
	    
	}

	@Then("it should navigate to the home page")
	public void it_should_navigate_to_the_home_page() {
		
		 sp.homescreen();
	}

	@Given("user enter the text in the search field")
	public void user_enter_the_text_in_the_search_field() {
		sp.Search("Mobile");
	    
	}

	@When("click the search button")
	public void click_the_search_button() {
		sp.Clicksearch();
	   
	}

	@Then("it should navigate to the search result page and display the relevent details")
	public void it_should_navigate_to_the_search_result_page_and_display_the_relevent_details() {
    sp.Result();
	}

}






