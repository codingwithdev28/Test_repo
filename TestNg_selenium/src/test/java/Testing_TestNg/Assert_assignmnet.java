package Testing_TestNg;

import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class Assert_assignmnet {

	    WebDriver driver;

	    @BeforeMethod
	    public void setup() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        driver.get("https://www.amazon.in/");
	    }

	    @Test
	    
	    (dataProvider = "searchData")
	    public void validateSearch(String searchKeyword) {

	        WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
	        WebElement searchButton = driver.findElement(By.id("nav-search-submit-button"));

	        
	        Assert.assertTrue(searchButton.isDisplayed(), "Search button not displayed");
	        Assert.assertTrue(searchButton.isEnabled(), "Search button not enabled");

	        searchBox.clear();
	        searchBox.sendKeys(searchKeyword);
	        searchButton.click();

	        
	        String title = driver.getTitle();
	        Assert.assertTrue(title.toLowerCase().contains(searchKeyword.toLowerCase())
	                || title.contains("Amazon"),
	                "Search results not displayed");
	    }

	    @DataProvider
	    (name = "searchData")
	    public Object[][] searchData() {
	        return new Object[][]{
	                {"imphr"},
	                {"578695"},
	                {"!@#$%^&*"},
	                {"shadgjhsa766543"},
	                {"iPhone 15"},        
	                {"Samsung"},          
	                {"4 star"},           
	                {"under 50000"},      
	                {"50% off"}           
	        };
	    }

	    @AfterMethod
	    public void tearDown() {
	        driver.quit();
	    }
	}
