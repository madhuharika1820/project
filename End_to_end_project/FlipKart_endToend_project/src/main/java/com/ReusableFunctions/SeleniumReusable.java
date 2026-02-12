package com.ReusableFunctions;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.Baseclass.Library;

public class SeleniumReusable extends Library{

	public SeleniumReusable(WebDriver driver) {
		this.driver=driver;
	}
	
	//enter the text of element
	public void EnterValue(WebElement element,String Text) {
		try {
			element.sendKeys(Text);
		}
		catch(Exception e) {
			System.out.println("no such element exception");
		}
	}
	
	//click the elements
	public void click(WebElement element) {
		try {
			element.click();
		}
		catch(Exception e) {
			System.out.println("no such element exception");
		}
	}
	
	//get the title of the page
	public void gettitle() {
		try {
			System.out.println(driver.getTitle());
		}
		catch(Exception e) {
			System.out.println("couldnot get the title");
		}
	}
	
	//take the screenshot of the testcase
	public void screenshot(String path) {
		TakesScreenshot ts= (TakesScreenshot)driver;
		File source=ts.getScreenshotAs(OutputType.FILE);
		try {
			FileUtils.copyFile(source,new File(path));
		}
		catch(Exception e)
		{
			System.out.println("screenshot not found");
		}
		
	}
}






























