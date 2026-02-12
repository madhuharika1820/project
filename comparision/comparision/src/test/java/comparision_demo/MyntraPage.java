package comparision_demo;




	import java.time.Duration;

	import org.openqa.selenium.*;
	import org.openqa.selenium.support.ui.*;

	public class MyntraPage {

	    WebDriver driver;
	    WebDriverWait wait;

	    // Locators
	    By searchIcon = By.className("desktop-searchBar");
	    By searchInput = By.className("desktop-searchBar");
	    By firstProductPrice = By.xpath("(//span[@class='product-discountedPrice'])[1]");

	    public MyntraPage(WebDriver driver) {
	        this.driver = driver;
	        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	    }

	    public double searchProduct(String product) {

	        driver.get("https://www.myntra.com");

	        // Click search box
	        wait.until(ExpectedConditions.visibilityOfElementLocated(searchIcon));
	        driver.findElement(searchIcon).click();

	        // Enter product
	        driver.findElement(searchInput).sendKeys(product + Keys.ENTER);

	        // Get price
	        wait.until(ExpectedConditions.visibilityOfElementLocated(firstProductPrice));

	        String price = driver.findElement(firstProductPrice)
	                             .getText()
	                             .replace("Rs. ", "")
	                             .replace(",", "");

	        return Double.parseDouble(price);
	    }
	}



