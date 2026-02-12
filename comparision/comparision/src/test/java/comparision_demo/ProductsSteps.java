package comparision_demo;


	import org.openqa.selenium.WebDriver;
	import org.testng.Assert;

	import io.cucumber.java.en.And;
	import io.cucumber.java.en.Given;
	import io.cucumber.java.en.Then;
	import io.cucumber.java.en.When;
	import comparision_demo.MyntraPage;

	public class ProductsSteps {
		

		    WebDriver driver;
		    double amazonPrice, flipkartPrice, myntraPrice;

		    AmazonPage amazon;
		    FilpkartPage flipkart;
		    MyntraPage myntra;
		    
		    
		    
		    @Given("user launches the browser")
		    public void user_launches_the_browser() {
		    	driver = DriverFactory.initDriver();
		     
		    }
		    @Given("user searches {string} on Amazon")
		    public void user_searches_on_amazon(String product) {
		    	amazon = new AmazonPage(driver);
		        amazonPrice = amazon.searchProduct(product);
		       // ScreenshotUtil.capture(driver, "amazon");
		        System.out.println("Amazon Price: " + amazonPrice);
		        
		    }
		    @Given("user searches {string} on Filpcart")
		    public void user_searches_on_filpcart(String product) {
		    	flipkart = new FilpkartPage(driver);
		        flipkartPrice = flipkart.searchProduct(product);
		       // ScreenshotUtil.capture(driver, "filpkart");
		        System.out.println("Flipkart Price: " + flipkartPrice);
		       
		    }
		    @Given("user searches {string} on myntra")
		    public void user_searches_on_myntra(String product) {
		    	 myntra = new MyntraPage(driver);
			        myntraPrice = myntra.searchProduct(product);
			        //ScreenshotUtil.capture(driver, "myntra");
			        System.out.println("Myntra Price: " + myntraPrice);
		       
		    }
		    @Given("user compares price on all websites")
		    public void user_compares_price_on_all_websites() {
		        
		    }
		    @Then("user Should navigate to lowest price site and add to cart")
		    public void user_should_navigate_to_lowest_price_site_and_add_to_cart() {
		    	double min = Math.min(amazonPrice,
	                     Math.min(flipkartPrice, myntraPrice));

	        if(min == amazonPrice) {
	            driver.get("https://www.amazon.in");
	        } else if(min == flipkartPrice) {
	            driver.get("https://www.flipkart.com");
	        } else {
	            driver.get("https://www.myntra.com");
	        }

	        Assert.assertTrue(min > 0);
	    }

	    @Then("Close browser")
	    public void closeBrowser() {
	        driver.quit();
	    }
		       
		    
		   

	}
		    
		    
		    
		    
		    
		    
		    
		    
		    
		    
		    
		    

		   /* @Given("User launches browser")
		    public void launchBrowser() {
		        driver = DriverFactory.initDriver();
		    }

		    @When("User searches {string} on Amazon")
		    public void searchAmazon(String product) {
		        amazon = new AmazonPage(driver);
		        amazonPrice = amazon.searchProduct(product);
		       // ScreenshotUtil.capture(driver, "amazon");
		        System.out.println("Amazon Price: " + amazonPrice);
		    }

		    @When("User searches {string} on Flipkart")
		    public void searchFlipkart(String product) {
		        flipkart = new FilpkartPage(driver);
		        flipkartPrice = flipkart.searchProduct(product);
		       // ScreenshotUtil.capture(driver, "filpkart");
		        System.out.println("Flipkart Price: " + flipkartPrice);
		    }

		    @When("User searches {string} on Myntra")
		    public void searchMyntra(String product) {
		        myntra = new MyntraPage(driver);
		        myntraPrice = myntra.searchProduct(product);
		        //ScreenshotUtil.capture(driver, "myntra");
		        System.out.println("Myntra Price: " + myntraPrice);
		    }

		    @Then("User should navigate to lowest price site and add to cart")
		    public void navigateLowest() {

		        double min = Math.min(amazonPrice,
		                     Math.min(flipkartPrice, myntraPrice));

		        if(min == amazonPrice) {
		            driver.get("https://www.amazon.in");
		        } else if(min == flipkartPrice) {
		            driver.get("https://www.flipkart.com");
		        } else {
		            driver.get("https://www.myntra.com");
		        }

		        Assert.assertTrue(min > 0);
		    }

		    @And("Close browser")
		    public void closeBrowser() {
		        driver.quit();
		    }
		}
*/

